import { useState, useEffect } from "react";
import { teacherAPI, publicAPI } from "../services/api";
import { toast } from "react-toastify";
import ConfirmDeleteModal from "../components/ConfirmDeleteModal";

const TeacherMarks = () => {
  const [students, setStudents] = useState([]);
  const [subjects, setSubjects] = useState([]);
  const [formData, setFormData] = useState({
    studentId: "",
    subjectId: "",
    marks: "",
  });
  const [errors, setErrors] = useState({});
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [message, setMessage] = useState("");
  const [mode, setMode] = useState("add"); // 'add' or 'update'
  const [showDeletePopup, setShowDeletePopup] = useState(false);

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      setLoading(true);
      const [studentsRes, subjectsRes] = await Promise.all([
        teacherAPI.getAllStudents(0, 100),
        publicAPI.getSubjects(),
      ]);
      setStudents(studentsRes.data.data.content || []);
      setSubjects(subjectsRes.data.data || []);
    } catch (err) {
      console.error("Failed to fetch data:", err);
    } finally {
      setLoading(false);
    }
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
    if (errors[name]) {
      setErrors((prev) => ({ ...prev, [name]: "" }));
    }
    setMessage("");
  };

  const validateMarks = (marks) => {
    const num = parseFloat(marks);
    return !isNaN(num) && num >= 0 && num <= 100;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    const newErrors = {};

    if (!formData.studentId) {
      newErrors.studentId = "Student is required";
    }
    if (!formData.subjectId) {
      newErrors.subjectId = "Subject is required";
    }
    if (!formData.marks) {
      newErrors.marks = "Marks are required";
    } else if (!validateMarks(formData.marks)) {
      newErrors.marks = "Marks must be between 0 and 100";
    }

    if (Object.keys(newErrors).length > 0) {
      setErrors(newErrors);
      return;
    }

    setSubmitting(true);
    try {
      if (mode === "add") {
        await teacherAPI.addMarks({
          studentId: Number(formData.studentId),
          subjectId: Number(formData.subjectId),
          marks: parseFloat(formData.marks),
        });
        toast.success("Marks added successfully");
        // setMessage('Marks added successfully!');
      } else {
        await teacherAPI.updateMarks({
          studentId: Number(formData.studentId),
          subjectId: Number(formData.subjectId),
          marks: parseFloat(formData.marks),
        });
        // setMessage("Marks updated successfully!");
        toast.success("Marks updated successfully!");
      }
      setFormData({
        studentId: "",
        subjectId: "",
        marks: "",
      });
      setTimeout(() => setMessage(""), 3000);
    } catch (err) {
      setMessage(err.response?.data?.message || "Failed to save marks");
    } finally {
      setSubmitting(false);
    }
  };

  const handleDelete = async () => {
    if (!formData.studentId || !formData.subjectId) {
      toast.warn("Please select student and subject");
      return;
    }

    setShowDeletePopup(true); // open popup
  };

  const confirmDelete = async () => {
    setShowDeletePopup(false);
    setSubmitting(true);

    try {
      await teacherAPI.deleteMarks(
        Number(formData.studentId),
        Number(formData.subjectId)
      );

      toast.success("Marks deleted successfully!");

      setFormData({
        studentId: "",
        subjectId: "",
        marks: "",
      });
    } catch (err) {
      toast.error(err.response?.data?.message || "Failed to delete marks");
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
      </div>
    );
  }

  return (
    <div className="space-y-6">
      <div className="bg-white shadow rounded-lg p-6">
        <div className="flex justify-between items-center mb-4">
          <h2 className="text-2xl font-bold text-gray-900">Manage Marks</h2>
          <div className="flex gap-2">
            <button
              onClick={() => setMode("add")}
              className={`px-4 py-2 rounded-md text-sm font-medium ${
                mode === "add"
                  ? "bg-indigo-600 text-white"
                  : "bg-gray-200 text-gray-700"
              }`}
            >
              Add
            </button>
            <button
              onClick={() => setMode("update")}
              className={`px-4 py-2 rounded-md text-sm font-medium ${
                mode === "update"
                  ? "bg-indigo-600 text-white"
                  : "bg-gray-200 text-gray-700"
              }`}
            >
              Update
            </button>
          </div>
        </div>

        {message && (
          <div
            className={`mb-4 px-4 py-3 rounded ${
              message.includes("success")
                ? "bg-green-50 border border-green-400 text-green-700"
                : "bg-red-50 border border-red-400 text-red-700"
            }`}
          >
            {message}
          </div>
        )}

        <form onSubmit={handleSubmit} className="space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
            <div>
              <label className="block text-sm font-medium text-gray-700">
                Student
              </label>
              <select
                name="studentId"
                value={formData.studentId}
                onChange={handleChange}
                className={`mt-1 block w-full px-3 py-2 border ${
                  errors.studentId ? "border-red-300" : "border-gray-300"
                } rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500`}
              >
                <option value="">Select a student</option>
                {students.map((student) => (
                  <option key={student.userId} value={student.userId}>
                    {student.name} ({student.email})
                  </option>
                ))}
              </select>
              {errors.studentId && (
                <p className="mt-1 text-sm text-red-600">{errors.studentId}</p>
              )}
            </div>

            <div>
              <label className="block text-sm font-medium text-gray-700">
                Subject
              </label>
              <select
                name="subjectId"
                value={formData.subjectId}
                onChange={handleChange}
                className={`mt-1 block w-full px-3 py-2 border ${
                  errors.subjectId ? "border-red-300" : "border-gray-300"
                } rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500`}
              >
                <option value="">Select a subject</option>
                {subjects.map((subject) => (
                  <option key={subject.subjectId} value={subject.subjectId}>
                    {subject.subjectName}
                  </option>
                ))}
              </select>
              {errors.subjectId && (
                <p className="mt-1 text-sm text-red-600">{errors.subjectId}</p>
              )}
            </div>

            <div>
              <label className="block text-sm font-medium text-gray-700">
                Marks (0-100)
              </label>
              <input
                type="number"
                name="marks"
                min="0"
                max="100"
                step="0.01"
                value={formData.marks}
                onChange={handleChange}
                className={`mt-1 block w-full px-3 py-2 border ${
                  errors.marks ? "border-red-300" : "border-gray-300"
                } rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500`}
              />
              {errors.marks && (
                <p className="mt-1 text-sm text-red-600">{errors.marks}</p>
              )}
            </div>
          </div>

          <div className="flex gap-2">
            <button
              type="submit"
              disabled={submitting}
              className="px-4 py-2 border border-transparent rounded-md shadow-sm text-sm font-medium text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 disabled:opacity-50"
            >
              {submitting
                ? "Saving..."
                : mode === "add"
                ? "Add Marks"
                : "Update Marks"}
            </button>
            {mode === "update" && (
              <button
                type="button"
                onClick={handleDelete}
                disabled={submitting}
                className="px-4 py-2 border border-transparent rounded-md shadow-sm text-sm font-medium text-white bg-red-600 hover:bg-red-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-red-500 disabled:opacity-50"
              >
                Delete Marks
              </button>
            )}
          </div>
        </form>
      </div>

      <ConfirmDeleteModal
        open={showDeletePopup}
        onCancel={() => setShowDeletePopup(false)}
        onConfirm={confirmDelete}
      />
    </div>
  );
};

export default TeacherMarks;
