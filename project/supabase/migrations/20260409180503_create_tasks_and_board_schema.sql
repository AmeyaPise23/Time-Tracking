/*
  # Create Tasks and Board Configuration Tables

  1. New Tables
    - `board_columns`
      - `id` (uuid, primary key)
      - `column_index` (integer, 0-6 for Mon-Sun)
      - `label` (text, day name)
      - `created_at` (timestamp)
    - `tasks`
      - `id` (uuid, primary key)
      - `column_index` (integer, 0-6)
      - `start_minute` (integer, 0-1440)
      - `duration` (integer, in minutes)
      - `title` (text)
      - `color` (text, hex color or preset name)
      - `created_at` (timestamp)
      - `updated_at` (timestamp)
  
  2. Security
    - Enable RLS on both tables
    - Allow public read/write for demo purposes
    - In production, add authentication policies
  
  3. Initial Data
    - Seed 7 board columns (Monday through Sunday)
    - Add sample tasks across different times and columns
*/

CREATE TABLE IF NOT EXISTS board_columns (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  column_index integer NOT NULL UNIQUE CHECK (column_index >= 0 AND column_index < 7),
  label text NOT NULL,
  created_at timestamptz DEFAULT now()
);

CREATE TABLE IF NOT EXISTS tasks (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  column_index integer NOT NULL CHECK (column_index >= 0 AND column_index < 7),
  start_minute integer NOT NULL CHECK (start_minute >= 0 AND start_minute <= 1440),
  duration integer NOT NULL CHECK (duration > 0 AND duration <= 1440),
  title text NOT NULL DEFAULT 'Untitled Task',
  color text NOT NULL DEFAULT 'blue',
  created_at timestamptz DEFAULT now(),
  updated_at timestamptz DEFAULT now(),
  CONSTRAINT valid_time_range CHECK (start_minute + duration <= 1440)
);

ALTER TABLE board_columns ENABLE ROW LEVEL SECURITY;
ALTER TABLE tasks ENABLE ROW LEVEL SECURITY;

CREATE POLICY "board_columns_public_read"
  ON board_columns FOR SELECT
  TO authenticated, anon
  USING (true);

CREATE POLICY "tasks_public_read"
  ON tasks FOR SELECT
  TO authenticated, anon
  USING (true);

CREATE POLICY "tasks_public_insert"
  ON tasks FOR INSERT
  TO authenticated, anon
  WITH CHECK (true);

CREATE POLICY "tasks_public_update"
  ON tasks FOR UPDATE
  TO authenticated, anon
  USING (true)
  WITH CHECK (true);

CREATE POLICY "tasks_public_delete"
  ON tasks FOR DELETE
  TO authenticated, anon
  USING (true);

INSERT INTO board_columns (column_index, label) VALUES
  (0, 'Monday'),
  (1, 'Tuesday'),
  (2, 'Wednesday'),
  (3, 'Thursday'),
  (4, 'Friday'),
  (5, 'Saturday'),
  (6, 'Sunday')
ON CONFLICT DO NOTHING;

INSERT INTO tasks (column_index, start_minute, duration, title, color) VALUES
  (0, 480, 60, 'Team Standup', 'blue'),
  (0, 600, 120, 'Project Planning', 'green'),
  (0, 900, 90, 'Client Call', 'purple'),
  (1, 420, 45, 'Morning Sync', 'blue'),
  (1, 540, 120, 'Design Review', 'pink'),
  (1, 780, 60, 'Development', 'green'),
  (2, 360, 60, 'All-Hands', 'red'),
  (2, 480, 180, 'Deep Work', 'green'),
  (2, 900, 60, 'Team Chat', 'blue'),
  (3, 540, 90, 'Strategy Meeting', 'purple'),
  (3, 720, 120, 'Code Review', 'orange'),
  (3, 900, 45, 'Retro Planning', 'pink'),
  (4, 360, 120, 'Kickoff', 'red'),
  (4, 600, 150, 'Feature Dev', 'green'),
  (4, 900, 60, 'Wrap-up', 'blue'),
  (5, 480, 90, 'Workshop', 'purple'),
  (5, 720, 120, 'Side Project', 'orange'),
  (6, 540, 60, 'Personal Time', 'pink');
