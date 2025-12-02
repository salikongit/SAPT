"use client";
import { Link, Outlet } from "react-router-dom";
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

const PublicLayout = () => {
  const [open, setOpen] = useState(false);

  const navLinks = [
    { name: "Home", link: "/" },
    { name: "About Us", link: "/about" },
    { name: "Contact Us", link: "/contact" },
  ];

  return (
    <div className="min-h-screen bg-gray-50">
      <Navbar className="mt-2">
        <NavBody>
          <NavbarLogo text="Student Tracker Pro" />

          {/* Desktop nav */}
          <NavItems items={navLinks} className="text-gray-700 font-medium" />

          <NavbarButton
            as={Link}
            to="/login"
            variant="dark"
            className="px-4 py-2 rounded-md text-white font-semibold"
          >
            Login
          </NavbarButton>
        </NavBody>

        {/* Mobile */}
        <MobileNav>
          <MobileNavHeader>
            <NavbarLogo text="Student Tracker Pro" />
            <MobileNavToggle isOpen={open} onClick={() => setOpen(!open)} />
          </MobileNavHeader>

          <MobileNavMenu isOpen={open} onClose={() => setOpen(false)}>
            {navLinks.map((item) => (
              <Link
                key={item.link}
                to={item.link}
                onClick={() => setOpen(false)}
                className="text-gray-800 text-lg font-medium"
              >
                {item.name}
              </Link>
            ))}

            <NavbarButton
              as={Link}
              to="/login"
              onClick={() => setOpen(false)}
              variant="dark"
              className="w-full text-white font-semibold"
            >
              Login
            </NavbarButton>
          </MobileNavMenu>
        </MobileNav>
      </Navbar>

      <main className="pt-24 pb-12 px-4">
        <Outlet />
      </main>
    </div>
  );
};

export default PublicLayout;
