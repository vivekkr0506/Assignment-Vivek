import nodemailer from "nodemailer";
import type { Enquiry, EnquirySender, Product } from "./types.js";

export class SmtpEnquirySender implements EnquirySender {
  private readonly transport = nodemailer.createTransport({
    host: process.env.SMTP_HOST ?? "localhost",
    port: Number(process.env.SMTP_PORT ?? 1025),
    secure: false,
  });

  async send(enquiry: Enquiry, product: Product): Promise<void> {
    const recipient = process.env.SALES_EMAIL ?? "sales@example.test";
    await this.transport.sendMail({
      from: process.env.MAIL_FROM ?? "catalogue@example.test",
      to: recipient,
      replyTo: enquiry.email,
      subject: `Product enquiry: ${product.title}`,
      text: [
        `Product: ${product.title} (ID ${product.id})`,
        `Name: ${enquiry.name}`,
        `Email: ${enquiry.email}`,
        `Phone: ${enquiry.phone || "Not provided"}`,
        `Message: ${enquiry.message || "No additional message"}`,
      ].join("\n"),
    });
  }
}
