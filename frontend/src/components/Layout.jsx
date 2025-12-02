"use client";
import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import { useState } from "react";
import {
  Navbar,
  NavBody,
  NavItems,
  MobileNav,
  NavbarLogo,
  NavbarButton,
  MobileNavHeader,
  MobileNavToggle,
  MobileNavMenu,
} from "@/components/ui/resizable-navbar";

const Layout = ({ children }) => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [isMobileMenuOpen, setIsMobileMenuOpen] = useState(false);

  const handleLogout = () => {
    logout();
    toast.success("Logged out successfully");
    navigate("/", { replace: true });
  };
  const getNavLinks = () => {
    if (!user) return [];
    switch (user.role) {
      case "STUDENT":
        return [
          { name: "Dashboard", link: "/student/dashboard" },
          { name: "Profile", link: "/student/profile" },
        ];
      case "TEACHER":
        return [
          { name: "Students", link: "/teacher/students" },
          { name: "Attendance", link: "/teacher/attendance" },
          { name: "Marks", link: "/teacher/marks" },
        ];
      case "ADMIN":
        return [
          { name: "Dashboard", link: "/admin/dashboard" },
          { name: "Attendance", link: "/admin/attendance" },
          { name: "Marks", link: "/admin/marks" },
          { name: "Performance", link: "/admin/performance" },
        ];
      default:
        return [];
    }
  };

  return (
    <div className="min-h-screen bg-gray-100">
      <Navbar>
        <NavBody>
          <NavbarLogo text="Student Tracker Pro" to={getNavLinks()[0]?.link} />

          <NavItems items={getNavLinks()} />

          <div className="hidden md:flex items-center gap-4">
            <span className="text-white/90 font-medium">
              {user?.name} ({user?.role})
            </span>
            <NavbarButton variant="primary" onClick={handleLogout}>
              Logout
            </NavbarButton>
          </div>
        </NavBody>

        {/* Mobile */}
        <MobileNav>
          <MobileNavHeader>
            <NavbarLogo text="Student Tracker Pro" />
            <MobileNavToggle
              isOpen={isMobileMenuOpen}
              onClick={() => setIsMobileMenuOpen(!isMobileMenuOpen)}
            />
          </MobileNavHeader>

          <MobileNavMenu
            isOpen={isMobileMenuOpen}
            onClose={() => setIsMobileMenuOpen(false)}
          >
            {getNavLinks().map((item) => (
              <Link
                key={item.link}
                to={item.link}
                onClick={() => setIsMobileMenuOpen(false)}
                className="text-white text-lg"
              >
                {item.name}
              </Link>
            ))}

            <NavbarButton
              onClick={() => {
                setIsMobileMenuOpen(false);
                handleLogout();
              }}
              variant="primary"
              className="w-full"
            >
              Logout
            </NavbarButton>
          </MobileNavMenu>
        </MobileNav>
      </Navbar>

      <main className="max-w-[95%] pt-24 mx-auto pb-6">{children}</main>
    </div>
  );
};

export default Layout;
