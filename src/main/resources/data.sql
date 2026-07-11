INSERT INTO hospitals (name, city, address) VALUES
                                                ('Apollo Hospital', 'Chennai', 'Greams Road'),
                                                ('Fortis Hospital', 'Bangalore', 'Bannerghatta Road'),
                                                ('Manipal Hospital', 'Bangalore', 'Old Airport Road'),
                                                ('AIIMS Delhi', 'New Delhi', 'Ansari Nagar'),
                                                ('Kokilaben Dhirubhai Ambani Hospital', 'Mumbai', 'Four Bunglows'),
                                                ('Christian Medical College', 'Vellore', 'Ida Scudder Road'),
                                                ('Narayana Health', 'Bangalore', 'Bommasandra'),
                                                ('Global Hospitals', 'Chennai', 'Perumbakkam'),
                                                ('Care Hospitals', 'Hyderabad', 'Banjara Hills'),
                                                ('KIMS Hospital', 'Hyderabad', 'Kondapur'),
                                                ('Ruby Hall Clinic', 'Pune', 'Sassoon Road'),
                                                ('Sahyadri Hospital', 'Pune', 'Deccan Gymkhana'),
                                                ('Medanta Hospital', 'Gurugram', 'Sector 38'),
                                                ('Max Super Speciality Hospital', 'New Delhi', 'Saket'),
                                                ('Sankara Nethralaya', 'Chennai', 'College Road');

-- Note: avg_service_time_minutes varies per hospital even for the same department,
-- simulating real differences in patient load, staffing, and hospital size.
-- AIIMS Delhi (govt, high volume) runs slower; smaller private clinics run faster.

INSERT INTO departments (name, avg_service_time_minutes, hospital_id) VALUES
-- 1: Apollo Hospital, Chennai (large private, moderate-fast)
('General OPD', 11, 1), ('Cardiology', 16, 1), ('Orthopedic', 13, 1), ('Dental', 7, 1),
-- 2: Fortis Hospital, Bangalore
('General OPD', 9, 2), ('Cardiology', 14, 2), ('Neurology', 19, 2), ('Dental', 8, 2),
-- 3: Manipal Hospital, Bangalore
('General OPD', 10, 3), ('Orthopedic', 11, 3), ('Pediatrics', 9, 3), ('Dermatology', 8, 3),
-- 4: AIIMS Delhi (govt, high patient volume -> slower)
('General OPD', 18, 4), ('Cardiology', 25, 4), ('Neurology', 28, 4), ('Oncology', 30, 4),
-- 5: Kokilaben Hospital, Mumbai (premium, efficient)
('General OPD', 8, 5), ('Cardiology', 13, 5), ('Orthopedic', 10, 5), ('Dental', 6, 5),
-- 6: Christian Medical College, Vellore (teaching hospital, moderate)
('General OPD', 14, 6), ('Pediatrics', 12, 6), ('Dermatology', 10, 6), ('Dental', 9, 6),
-- 7: Narayana Health, Bangalore
('General OPD', 10, 7), ('Cardiology', 15, 7), ('Oncology', 22, 7), ('Orthopedic', 12, 7),
-- 8: Global Hospitals, Chennai
('General OPD', 12, 8), ('Ophthalmology', 11, 8), ('Dental', 8, 8), ('Dermatology', 9, 8),
-- 9: Care Hospitals, Hyderabad
('General OPD', 9, 9), ('Cardiology', 15, 9), ('Neurology', 17, 9), ('Pediatrics', 10, 9),
-- 10: KIMS Hospital, Hyderabad
('General OPD', 10, 10), ('Orthopedic', 13, 10), ('Dental', 7, 10), ('Dermatology', 8, 10),
-- 11: Ruby Hall Clinic, Pune
('General OPD', 11, 11), ('Cardiology', 16, 11), ('Oncology', 21, 11), ('Pediatrics', 11, 11),
-- 12: Sahyadri Hospital, Pune
('General OPD', 9, 12), ('Orthopedic', 12, 12), ('Neurology', 18, 12), ('Dental', 7, 12),
-- 13: Medanta Hospital, Gurugram (premium, high-end, efficient)
('General OPD', 7, 13), ('Cardiology', 12, 13), ('Orthopedic', 10, 13), ('Oncology', 19, 13),
-- 14: Max Super Speciality Hospital, New Delhi
('General OPD', 10, 14), ('Cardiology', 15, 14), ('Neurology', 20, 14), ('Dermatology', 9, 14),
-- 15: Sankara Nethralaya, Chennai (specialty eye hospital, fast/focused)
('General OPD', 8, 15), ('Ophthalmology', 9, 15), ('Dental', 7, 15), ('Pediatrics', 9, 15);