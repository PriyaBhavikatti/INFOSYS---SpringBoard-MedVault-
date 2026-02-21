package com.medvault.config;

import com.medvault.model.*;
import com.medvault.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

        private final UserRepository userRepo;
        private final HospitalRepository hospitalRepo;
        private final DoctorRepository doctorRepo;
        private final NotificationRepository notifRepo;
        private final PasswordEncoder passwordEncoder;

        public DataSeeder(UserRepository userRepo, HospitalRepository hospitalRepo,
                        DoctorRepository doctorRepo, NotificationRepository notifRepo,
                        PasswordEncoder passwordEncoder) {
                this.userRepo = userRepo;
                this.hospitalRepo = hospitalRepo;
                this.doctorRepo = doctorRepo;
                this.notifRepo = notifRepo;
                this.passwordEncoder = passwordEncoder;
        }

        @Override
        public void run(String... args) {
                if (hospitalRepo.count() > 0)
                        return;

                Hospital apollo = hospitalRepo.save(Hospital.builder().name("Apollo Hospitals").type("Multi Specialty")
                                .address("Bangalore").rating(4.8)
                                .specialists(List.of("Cardiology", "Neurology", "Oncology")).build());
                Hospital manipal = hospitalRepo.save(Hospital.builder().name("Manipal Hospitals")
                                .type("Multi Specialty").address("Bangalore").rating(4.7)
                                .specialists(List.of("Orthopedics", "Cardiology", "Pediatrics")).build());
                Hospital fortis = hospitalRepo.save(Hospital.builder().name("Fortis Hospital")
                                .type("Cardiology & Orthopedics").address("Bangalore").rating(4.6)
                                .specialists(List.of("Cardiology", "Orthopedics")).build());
                Hospital columbia = hospitalRepo.save(Hospital.builder().name("Columbia Asia Hospital")
                                .type("General Medicine").address("Bangalore").rating(4.5)
                                .specialists(List.of("General Medicine", "Gynecology")).build());
                Hospital narayana = hospitalRepo.save(Hospital.builder().name("Narayana Health").type("Multi Specialty")
                                .address("Bangalore").rating(4.9)
                                .specialists(List.of("Oncology", "Cardiology", "Pediatrics")).build());
                Hospital aster = hospitalRepo.save(Hospital.builder().name("Aster CMI Hospital")
                                .type("Neurology & Pediatrics").address("Bangalore").rating(4.6)
                                .specialists(List.of("Neurology", "Pediatrics")).build());

                User patient1 = userRepo.save(User.builder().name("Ananya Iyer").email("patient@medvault.com")
                                .password(passwordEncoder.encode("Patient@123")).role(User.Role.PATIENT)
                                .phone("+91 9876543211").dob("1995-05-14").bloodGroup("O+")
                                .address("Koramangala, Bangalore").allergies("Penicillin").conditions("PCOS").build());
                userRepo.save(User.builder().name("Richa Mehta").email("richa@medvault.com")
                                .password(passwordEncoder.encode("Patient@123")).role(User.Role.PATIENT)
                                .phone("+91 9988776655").dob("1992-08-22").bloodGroup("A+")
                                .address("Indiranagar, Bangalore").allergies("None").conditions("Pregnancy").build());
                userRepo.save(User.builder().name("MedVault Admin").email("admin@medvault.com")
                                .password(passwordEncoder.encode("Admin@123")).role(User.Role.ADMIN).build());

                User u1 = userRepo.save(User.builder().name("Dr. Sneha Deshmukh").email("sneha.doc@medvault.com")
                                .password(passwordEncoder.encode("Doctor@123")).role(User.Role.DOCTOR)
                                .phone("+91 9800000001").build());
                doctorRepo.save(Doctor.builder().name("Dr. Sneha Deshmukh").specialty("Gynecologist")
                                .experience("12 years").phone("+91 9800000001").email("sneha.doc@medvault.com")
                                .initial("SD").hospital(columbia).user(u1)
                                .bio("Dr. Sneha Deshmukh is a highly experienced gynecologist specializing in women's reproductive health, high-risk pregnancies, and fertility treatments.")
                                .services(List.of("High-Risk Pregnancy Management",
                                                "Infertility Evaluation & Treatment", "PCOS Management",
                                                "Menstrual Disorders Treatment", "Gynecological Surgeries",
                                                "Cervical Cancer Screening"))
                                .availability("Monday to Saturday (10:00 AM – 5:00 PM)").build());

                User u2 = userRepo.save(User.builder().name("Dr. Arvind Kumar").email("arvind.doc@medvault.com")
                                .password(passwordEncoder.encode("Doctor@123")).role(User.Role.DOCTOR)
                                .phone("+91 9800000002").build());
                doctorRepo.save(Doctor.builder().name("Dr. Arvind Kumar").specialty("Oncologist").experience("18 years")
                                .phone("+91 9800000002").email("arvind.doc@medvault.com").initial("AK")
                                .hospital(narayana).user(u2)
                                .bio("Dr. Arvind Kumar is a leading oncologist specializing in medical oncology with expertise in chemotherapy, targeted therapy, and immunotherapy.")
                                .services(List.of("Cancer Diagnosis", "Chemotherapy", "Targeted Therapy",
                                                "Immunotherapy", "Palliative Care"))
                                .availability("Monday to Friday (9:00 AM – 4:00 PM)").build());

                User u3 = userRepo.save(User.builder().name("Dr. Priya Sharma").email("priya.doc@medvault.com")
                                .password(passwordEncoder.encode("Doctor@123")).role(User.Role.DOCTOR)
                                .phone("+91 9800000003").build());
                doctorRepo.save(Doctor.builder().name("Dr. Priya Sharma").specialty("Cardiologist")
                                .experience("14 years").phone("+91 9800000003").email("priya.doc@medvault.com")
                                .initial("PS").hospital(manipal).user(u3)
                                .bio("Dr. Priya Sharma is an interventional cardiologist specializing in coronary artery disease and advanced cardiac imaging.")
                                .services(List.of("Echocardiography", "Cardiac Catheterization", "Angioplasty",
                                                "Heart Failure Management", "Preventive Cardiology"))
                                .availability("Tuesday to Saturday (11:00 AM – 6:00 PM)").build());

                User u4 = userRepo.save(User.builder().name("Dr. Swathi Rao").email("swathi.doc@medvault.com")
                                .password(passwordEncoder.encode("Doctor@123")).role(User.Role.DOCTOR)
                                .phone("+91 9800000004").build());
                doctorRepo.save(Doctor.builder().name("Dr. Swathi Rao").specialty("Pediatrician").experience("10 years")
                                .phone("+91 9800000004").email("swathi.doc@medvault.com").initial("SR").hospital(aster)
                                .user(u4)
                                .bio("Dr. Swathi Rao is a compassionate pediatrician dedicated to the health of children from newborns to adolescents.")
                                .services(List.of("Well-Baby Checkups", "Vaccinations",
                                                "Growth & Development Monitoring", "Pediatric Infections",
                                                "Adolescent Medicine"))
                                .availability("Monday to Saturday (9:00 AM – 5:00 PM)").build());

                User u5 = userRepo.save(User.builder().name("Dr. Rajeev Menon").email("rajeev.doc@medvault.com")
                                .password(passwordEncoder.encode("Doctor@123")).role(User.Role.DOCTOR)
                                .phone("+91 9800000005").build());
                doctorRepo.save(Doctor.builder().name("Dr. Rajeev Menon").specialty("Cardiologist")
                                .experience("20 years").phone("+91 9800000005").email("rajeev.doc@medvault.com")
                                .initial("RM").hospital(fortis).user(u5)
                                .bio("Dr. Rajeev Menon is a senior cardiologist with two decades of experience managing complex heart conditions.")
                                .services(List.of("Cardiac Surgery", "Electrophysiology", "Pacemaker Implantation",
                                                "Stress Testing", "Holter Monitoring"))
                                .availability("Monday to Friday (10:00 AM – 3:00 PM)").build());

                User u6 = userRepo.save(User.builder().name("Dr. Karthik Nair").email("karthik.doc@medvault.com")
                                .password(passwordEncoder.encode("Doctor@123")).role(User.Role.DOCTOR)
                                .phone("+91 9800000006").build());
                doctorRepo.save(Doctor.builder().name("Dr. Karthik Nair").specialty("General Physician")
                                .experience("8 years").phone("+91 9800000006").email("karthik.doc@medvault.com")
                                .initial("KN").hospital(apollo).user(u6)
                                .bio("Dr. Karthik Nair provides comprehensive primary care for all ages, focusing on preventive medicine and chronic disease management.")
                                .services(List.of("General Consultations", "Chronic Disease Management",
                                                "Preventive Health Checkups", "Minor Procedures",
                                                "Health Certifications"))
                                .availability("Monday to Saturday (8:00 AM – 4:00 PM)").build());

                notifRepo.save(Notification.builder().user(patient1).title("Welcome to MedVault! \uD83C\uDF89")
                                .description("Your account has been created. Start by booking your first appointment.")
                                .type("info").read(false).build());
                notifRepo.save(Notification.builder().user(patient1).title("Prescription Refill Reminder").description(
                                "Your Metformin prescription is due for refill. Please consult your doctor.")
                                .type("prescription").read(false).build());
                notifRepo.save(Notification.builder().user(patient1).title("Health Checkup Reminder")
                                .description("You are due for your annual health checkup. Book an appointment today!")
                                .type("checkup").read(true).build());
        }
}
