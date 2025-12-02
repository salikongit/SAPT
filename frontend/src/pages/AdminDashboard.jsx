import { useState, useEffect } from "react";
import { adminAPI, publicAPI } from "../services/api";
import {
  BarChart,
  Bar,
  LineChart,
  Line,
  PieChart,
  Pie,
  Cell,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  Legend,
  ResponsiveContainer,
} from "recharts";

const COLORS = ["#0088FE", "#00C49F", "#FFBB28", "#FF8042", "#8884d8"];

const AdminDashboard = () => {
  const [subjects, setSubjects] = useState([]);
  const [selectedSubject, setSelectedSubject] = useState("");
  const [attendanceSummary, setAttendanceSummary] = useState(null);
  const [marksSummary, setMarksSummary] = useState(null);
  const [performance, setPerformance] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchSubjects();
    fetchOverallPerformance();
  }, []);

  useEffect(() => {
    if (selectedSubject) {
      fetchSubjectData();
    }
  }, [selectedSubject]);

  const fetchSubjects = async () => {
    try {
      const response = await publicAPI.getSubjects();
      setSubjects(response.data.data || []);
      if (response.data.data && response.data.data.length > 0) {
        setSelectedSubject(response.data.data[0].subjectId.toString());
      }
    } catch (err) {
      console.error("Failed to fetch subjects:", err);
    }
  };

  const fetchSubjectData = async () => {
    try {
      setLoading(true);
      const [attendanceRes, marksRes] = await Promise.all([
        adminAPI.getAttendanceSummary(selectedSubject),
        adminAPI.getMarksSummary(selectedSubject),
      ]);
      setAttendanceSummary(attendanceRes.data.data);
      setMarksSummary(marksRes.data.data);
    } catch (err) {
      console.error("Failed to fetch subject data:", err);
    } finally {
      setLoading(false);
    }
  };

  const fetchOverallPerformance = async () => {
    try {
      const response = await adminAPI.getOverallPerformance();
      setPerformance(response.data.data || []);
    } catch (err) {
      console.error("Failed to fetch performance:", err);
    }
  };

  const attendanceChartData =
    attendanceSummary?.studentPercentages?.map((sa) => ({
      name: sa.studentName,
      percentage: sa.percentage,
    })) || [];

  const dailyTrendData =
    attendanceSummary?.dailyTrend?.map((dt) => ({
      date: new Date(dt.date).toLocaleDateString(),
      present: dt.present,
      total: dt.total,
      percentage: (dt.present / dt.total) * 100,
    })) || [];

  const marksChartData =
    marksSummary?.marksTrend?.map((mp) => ({
      name: mp.studentName,
      marks: mp.marks,
    })) || [];

  const performanceChartData = performance.map((p) => ({
    name: p.studentName,
    overallScore: p.overallScore || 0,
    averageMarks: p.averageMarks || 0,
    attendance: p.attendancePercentage || 0,
  }));

  return (
    <div className="space-y-6">
      <div className="bg-white shadow rounded-lg p-6">
        <h2 className="text-2xl font-bold text-gray-900 mb-4">
          Admin Dashboard
        </h2>

        <div className="mb-4">
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Select Subject
          </label>
          <select
            value={selectedSubject}
            onChange={(e) => setSelectedSubject(e.target.value)}
            className="block w-full md:w-64 px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500"
          >
            {subjects.map((subject) => (
              <option key={subject.subjectId} value={subject.subjectId}>
                {subject.subjectName}
              </option>
            ))}
          </select>
        </div>

        {loading ? (
          <div className="flex items-center justify-center py-12">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          </div>
        ) : (
          <>
            {attendanceSummary && (
              <div className="mb-6">
                <h3 className="text-lg font-semibold mb-4">
                  Attendance Summary - {attendanceSummary.subjectName}
                </h3>
                <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-4">
                  <div className="bg-blue-50 p-4 rounded-lg">
                    <p className="text-sm text-gray-600">Average Attendance</p>
                    <p className="text-2xl font-bold text-blue-600">
                      {attendanceSummary.averageAttendance?.toFixed(2) || "N/A"}
                      %
                    </p>
                  </div>
                </div>

                <div className="grid grid-cols-1 lg:grid-cols-2 gap-6 mb-6">
                  <div>
                    <h4 className="text-md font-semibold mb-2">
                      Student Attendance Percentages
                    </h4>
                    {attendanceChartData.length > 0 ? (
                      <ResponsiveContainer width="100%" height={300}>
                        <BarChart data={attendanceChartData}>
                          <CartesianGrid strokeDasharray="3 3" />
                          <XAxis
                            dataKey="name"
                            angle={-45}
                            textAnchor="end"
                            height={100}
                          />
                          <YAxis />
                          <Tooltip />
                          <Legend />
                          <Bar dataKey="percentage" fill="#8884d8" />
                        </BarChart>
                      </ResponsiveContainer>
                    ) : (
                      <p className="text-gray-500">No data available</p>
                    )}
                  </div>

                  <div>
                    <h4 className="text-md font-semibold mb-2">Daily Trend</h4>
                    {dailyTrendData.length > 0 ? (
                      <ResponsiveContainer width="100%" height={300}>
                        <LineChart data={dailyTrendData}>
                          <CartesianGrid strokeDasharray="3 3" />
                          <XAxis dataKey="date" />
                          <YAxis />
                          <Tooltip />
                          <Legend />
                          <Line
                            type="monotone"
                            dataKey="percentage"
                            stroke="#8884d8"
                            name="Attendance %"
                          />
                        </LineChart>
                      </ResponsiveContainer>
                    ) : (
                      <p className="text-gray-500">No data available</p>
                    )}
                  </div>
                </div>
              </div>
            )}

            {marksSummary && (
              <div className="mb-6">
                <h3 className="text-lg font-semibold mb-4">
                  Marks Summary - {marksSummary.subjectName}
                </h3>
                <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-4">
                  <div className="bg-green-50 p-4 rounded-lg">
                    <p className="text-sm text-gray-600">Average Marks</p>
                    <p className="text-2xl font-bold text-green-600">
                      {marksSummary.averageMarks?.toFixed(2) || "N/A"}
                    </p>
                  </div>
                  <div className="bg-blue-50 p-4 rounded-lg">
                    <p className="text-sm text-gray-600">Highest Marks</p>
                    <p className="text-2xl font-bold text-blue-600">
                      {marksSummary.highestMarks?.toFixed(2) || "N/A"}
                    </p>
                  </div>
                  <div className="bg-red-50 p-4 rounded-lg">
                    <p className="text-sm text-gray-600">Lowest Marks</p>
                    <p className="text-2xl font-bold text-red-600">
                      {marksSummary.lowestMarks?.toFixed(2) || "N/A"}
                    </p>
                  </div>
                </div>

                <div>
                  <h4 className="text-md font-semibold mb-2">Student Marks</h4>
                  {marksChartData.length > 0 ? (
                    <ResponsiveContainer width="100%" height={300}>
                      <BarChart data={marksChartData}>
                        <CartesianGrid strokeDasharray="3 3" />
                        <XAxis
                          dataKey="name"
                          angle={-45}
                          textAnchor="end"
                          height={100}
                        />
                        <YAxis />
                        <Tooltip />
                        <Legend />
                        <Bar dataKey="marks" fill="#8884d8" />
                      </BarChart>
                    </ResponsiveContainer>
                  ) : (
                    <p className="text-gray-500">No data available</p>
                  )}
                </div>
              </div>
            )}
          </>
        )}
      </div>

      <div className="bg-white shadow rounded-lg p-6">
        <h3 className="text-lg font-semibold mb-4">Overall Performance</h3>
        {performanceChartData.length > 0 ? (
          <ResponsiveContainer width="100%" height={400}>
            <BarChart data={performanceChartData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="name" angle={-45} textAnchor="end" height={100} />
              <YAxis />
              <Tooltip />
              <Legend />
              <Bar dataKey="overallScore" fill="#8884d8" name="Overall Score" />
              <Bar dataKey="averageMarks" fill="#82ca9d" name="Average Marks" />
              <Bar dataKey="attendance" fill="#ffc658" name="Attendance %" />
            </BarChart>
          </ResponsiveContainer>
        ) : (
          <p className="text-gray-500">No performance data available</p>
        )}
      </div>
    </div>
  );
};

export default AdminDashboard;
