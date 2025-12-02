import { useState } from "react";
import styled from "styled-components";
import EmailIcon from "@mui/icons-material/Email";
import PhoneIcon from "@mui/icons-material/Phone";
import PersonIcon from "@mui/icons-material/Person";
import { toast } from "react-toastify";

export default function Contact() {
  const [form, setForm] = useState({ name: "", email: "", message: "" });

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = (e) => {
    e.preventDefault();
    toast.success("Query submitted successfully!");
    setForm({ name: "", email: "", message: "" });
  };

  return (
    <Container>
      <div className="form-container">
        <h2 className="title">Contact Us</h2>

        <form className="form" onSubmit={handleSubmit}>
          {/* Name */}
          <div className="form-group">
            <label htmlFor="name">
              <PersonIcon fontSize="small" /> Name
            </label>
            <input
              name="name"
              id="name"
              value={form.name}
              onChange={handleChange}
              required
            />
          </div>

          {/* Email */}
          <div className="form-group">
            <label htmlFor="email">
              <EmailIcon fontSize="small" /> Email
            </label>
            <input
              type="email"
              name="email"
              id="email"
              value={form.email}
              onChange={handleChange}
              required
            />
          </div>

          {/* Message */}
          <div className="form-group">
            <label htmlFor="message">Query</label>
            <textarea
              name="message"
              id="message"
              rows={6}
              value={form.message}
              onChange={handleChange}
              required
            />
          </div>

          <button type="submit" className="form-submit-btn">
            Submit
          </button>
        </form>

        <div className="contact-number">
          <PhoneIcon fontSize="small" /> Admin Contact:{" "}
          <span>+91 9876543210</span>
        </div>
      </div>
    </Container>
  );
}

const Container = styled.div`
  display: flex;
  justify-content: center;
  margin-top: 50px;

  .form-container {
    width: 750px;
    background: linear-gradient(#212121, #212121) padding-box,
      linear-gradient(145deg, transparent 35%, #e81cff, #40c9ff) border-box;
    border: 2px solid transparent;
    padding: 38px 30px;
    border-radius: 16px;
    font-family: inherit;
    color: white;
    display: flex;
    flex-direction: column;
    gap: 24px;
  }

  .title {
    font-size: 26px;
    font-weight: 700;
    text-align: center;
    margin-bottom: 10px;
  }

  .form {
    display: flex;
    flex-direction: column;
    gap: 19px;
  }

  .form-group {
    display: flex;
    flex-direction: column;
    gap: 6px;
  }

  label {
    font-size: 13px;
    color: #9f9f9f;
    font-weight: 600;
    display: flex;
    align-items: center;
    gap: 6px;
  }

  input,
  textarea {
    width: 100%;
    padding: 12px 16px;
    border-radius: 8px;
    background-color: transparent;
    border: 1px solid #454545;
    font-size: 14px;
    color: white;
  }

  input:focus,
  textarea:focus {
    outline: none;
    border-color: #e81cff;
  }

  textarea {
    resize: none;
  }

  .form-submit-btn {
    align-self: flex-start;
    background: #313131;
    border: 1px solid #414141;
    padding: 12px 22px;
    border-radius: 8px;
    color: white;
    font-weight: 600;
    cursor: pointer;
    transition: 0.25s;
  }

  .form-submit-btn:hover {
    background-color: #ffffff;
    color: #111;
  }

  .contact-number {
    text-align: center;
    margin-top: 10px;
    font-size: 14px;
    color: #bdbdbd;
  }

  .contact-number span {
    color: white;
    font-weight: 600;
  }
`;
