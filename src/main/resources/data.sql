-- Insert Genres
INSERT INTO genres (name, description, created_at, updated_at) VALUES
('Fiction', 'Imaginative literature including novels and short stories', CURRENT_TIMESTAMP(), NULL),
('Non-Fiction', 'Factual literature based on real events and information', CURRENT_TIMESTAMP(), NULL),
('Science Fiction', 'Speculative fiction dealing with futuristic concepts', CURRENT_TIMESTAMP(), NULL),
('Mystery', 'Suspenseful stories involving crime and investigation', CURRENT_TIMESTAMP(), NULL),
('Romance', 'Love stories and romantic relationships', CURRENT_TIMESTAMP(), NULL),
('Biography', 'Accounts of people''s lives', CURRENT_TIMESTAMP(), NULL),
('History', 'Records of past events and civilizations', CURRENT_TIMESTAMP(), NULL),
('Technology', 'Books about computers, software, and tech', CURRENT_TIMESTAMP(), NULL);

-- Insert Users (password is 'password' encoded)
INSERT INTO users (name, email, password, role, created_at, updated_at) VALUES
('John Smith', 'john@library.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'MEMBER', CURRENT_TIMESTAMP(), NULL),
('Jane Doe', 'jane@library.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'MEMBER', CURRENT_TIMESTAMP(), NULL),
('Librarian Admin', 'admin@library.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'LIBRARIAN', CURRENT_TIMESTAMP(), NULL),
('Bob Wilson', 'bob@library.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'MEMBER', CURRENT_TIMESTAMP(), NULL);

-- Insert Books
INSERT INTO books (title, author, isbn, description, genre_id, total_copies, available_copies, created_at, updated_at) VALUES
('The Great Gatsby', 'F. Scott Fitzgerald', '978-0743273565', 'A story of the fabulously wealthy Jay Gatsby and his love for the beautiful Daisy Buchanan', 1, 3, 3, CURRENT_TIMESTAMP(), NULL),
('To Kill a Mockingbird', 'Harper Lee', '978-0446310789', 'The story of young Scout Finch and her father Atticus in a racially divided Alabama town', 1, 2, 2, CURRENT_TIMESTAMP(), NULL),
('1984', 'George Orwell', '978-0451524935', 'A dystopian novel about totalitarianism and surveillance society', 3, 2, 2, CURRENT_TIMESTAMP(), NULL),
('The Hobbit', 'J.R.R. Tolkien', '978-0547928241', 'A fantasy novel about Bilbo Baggins'' journey with thirteen dwarves', 1, 2, 2, CURRENT_TIMESTAMP(), NULL),
('Clean Code', 'Robert C. Martin', '978-0132350884', 'A handbook of agile software craftsmanship', 8, 1, 1, CURRENT_TIMESTAMP(), NULL),
('Design Patterns', 'Erich Gamma', '978-0201633610', 'Elements of Reusable Object-Oriented Software', 8, 1, 1, CURRENT_TIMESTAMP(), NULL),
('The Art of War', 'Sun Tzu', '978-0140439199', 'Ancient Chinese text on military strategy', 7, 1, 1, CURRENT_TIMESTAMP(), NULL),
('Pride and Prejudice', 'Jane Austen', '978-0141439518', 'A romantic novel of manners', 5, 2, 2, CURRENT_TIMESTAMP(), NULL);
