import React from "react";
import { Link } from "react-router-dom";
import { DottedGlowBackground } from "@/components/ui/dotted-glow-background";

export default function Landing() {
  return (
    <section className="relative flex items-center rounded-full bg-gray-900 shadow-[0_12px_55px_rgba(0,0,0,3.0)] justify-center h-[84vh] px-4 text-center overflow-hidden">
      {/* Animated Background */}
      <DottedGlowBackground
        className="pointer-events-none mask-radial-to-90% mask-radial-at-center opacity-25 dark:opacity-100"
        opacity={1}
        gap={10}
        radius={4.6}
        colorLightVar="--color-neutral-200"
        glowColorLightVar="--color-neutral-100"
        colorDarkVar="--color-neutral-100"
        glowColorDarkVar="--color-sky-100"
        backgroundOpacity={0}
        speedMin={0.2}
        speedMax={0.6}
        speedScale={1}
      />

      {/* Content */}
      <div className="relative z-10 max-w-3xl">
        <h1 className="text-5xl font-black text-gray-300 sm:text-6xl dark:text-white">
          Track Student Progress Effortlessly
        </h1>

        <p className="mt-5 text-gray-500 text-lg sm:text-xl dark:text-gray-300">
          Attendance • Marks • Performance — all monitored in a single smart
          dashboard.
        </p>

        <div className="mt-10 flex justify-center gap-4 flex-wrap">
          <Link
            to="/register"
            className="bg-violet-700 hover:bg-violet-800 text-white px-8 py-3 rounded-lg shadow-lg text-lg font-semibold transition"
          >
            Register as Student
          </Link>

          <Link
            to="/login"
            className="bg-neutral-800 hover:bg-neutral-900 text-white px-8 py-3 rounded-lg shadow-lg text-lg font-semibold transition dark:bg-white dark:text-black dark:hover:bg-gray-200"
          >
            Login
          </Link>
        </div>
      </div>
    </section>
  );
}
