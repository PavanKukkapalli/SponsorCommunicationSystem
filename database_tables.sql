CREATE TABLE sponsors (

    id INT PRIMARY KEY AUTO_INCREMENT,

    company_name VARCHAR(100) NOT NULL,

    contact_person VARCHAR(100) NOT NULL,

    email VARCHAR(100) UNIQUE NOT NULL,

    phone VARCHAR(20),

    industry VARCHAR(100),

    sponsorship_type VARCHAR(50),

    amount DECIMAL(10,2),

    status VARCHAR(30),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP

);
DESCRIBE sponsors;
