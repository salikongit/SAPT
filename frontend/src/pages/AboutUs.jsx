import EmailIcon from "@mui/icons-material/Email";
import GitHubIcon from "@mui/icons-material/GitHub";
import LinkedInIcon from "@mui/icons-material/LinkedIn";
import GlassCard from "../components/GlassCard";

import salik from "../../public/assets/salik.png";
import chaitaili from "../../public/assets/Chaitali_Barhate.jpg";
import aakash from "../../public/assets/aakash.jpg";

export default function AboutUs() {
  const developers = [
    {
      name: "Chaitali Barhate",
      img: chaitaili,
      github: "https://github.com/Chaitu-git2001",
      linkedin: "https://www.linkedin.com/in/chaitali-barhate/",
      email: "mailto:cbarhate40@gmail.com",
    },
    {
      name: "Mohammad Salik Mulla",
      img: salik,
      github: "https://github.com/salikongit",
      linkedin: "https://www.linkedin.com/in/mohammad-salik-mulla-b81657233/",
      email: "mailto:mohammadsalik.mulla.cmaug.com",
    },
    {
      name: "Aakash Kharade",
      img: aakash,
      github: "https://github.com/aakashk143",
      linkedin: "https://www.linkedin.com/in/aakash-kharade-b6b64422b/",
      email: "mailto:dev3@example.com",
    },
  ];

  return (
    <section className="py-16 px-8">
      <h2 className="text-4xl font-bold text-center underline mb-14 text-gray-700">
        Meet the Developers
      </h2>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-12 max-w-7xl mx-auto justify-items-center">
        {developers.map((dev, idx) => (
          <GlassCard key={idx}>
            <img
              src={dev.img}
              alt={dev.name}
              className="w-28 h-38 rounded-full mx-auto mb-3 border-2 border-violet-600 object-cover"
            />
            <h3 className="text-xl font-semibold mb-1">{dev.name}</h3>

            <div className="flex justify-center gap-6 text-3xl mt-3">
              <a href={dev.github} target="_blank">
                <GitHubIcon className="text-gray-800 hover:text-violet-700 transition cursor-pointer" />
              </a>
              <a href={dev.linkedin} target="_blank">
                <LinkedInIcon className="text-blue-700 hover:text-violet-700 transition cursor-pointer" />
              </a>
              <a href={dev.email}>
                <EmailIcon className="text-red-600 hover:text-violet-700 transition cursor-pointer" />
              </a>
            </div>
          </GlassCard>
        ))}
      </div>
    </section>
  );
}
