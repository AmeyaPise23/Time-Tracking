import { useState, useEffect } from 'react';
import { Board } from './components/Board';
import { Sidebar } from './components/Sidebar';
import { ProjectsView } from './components/ProjectsView';
import { MilestonesView } from './components/MilestonesView';
import { TimeTracker } from './components/TimeTracker';
import { useScheduleStore } from './store/scheduleStore';

type View = 'board' | 'projects' | 'milestones' | 'timetracker';

function App() {
  const [currentView, setCurrentView] = useState<View>('board');
  const projects = useScheduleStore(state => state.projects);
  const milestones = useScheduleStore(state => state.milestones);
  const fetchProjects = useScheduleStore(state => state.fetchProjects);
  const fetchMilestones = useScheduleStore(state => state.fetchMilestones);

  useEffect(() => {
    fetchProjects();
    fetchMilestones();
  }, [fetchProjects, fetchMilestones]);

  const handleSelectProject = (projectId: string) => {
    // Navigate to project view
    // TODO: Implement project detail view if needed
    console.log('Selected project:', projectId);
  };

  const handleSelectMilestone = (milestoneId: string) => {
    // Navigate to milestone view
    // TODO: Implement milestone detail view if needed
    console.log('Selected milestone:', milestoneId);
  };

  return (
    <div className="flex h-screen bg-white">
      {/* Sidebar */}
      <Sidebar
        projects={projects}
        milestones={milestones}
        onSelectProject={handleSelectProject}
        onSelectMilestone={handleSelectMilestone}
        selectedView={currentView}
        onViewChange={setCurrentView}
      />

      {/* Main Content */}
      <div className="flex-1 overflow-hidden">
        {currentView === 'board' && <Board />}
        {currentView === 'projects' && (
          <ProjectsView
            projects={projects.map((p) => ({
              ...p,
              taskCount: Math.floor(Math.random() * 20) + 1,
            }))}
            onSelectProject={handleSelectProject}
          />
        )}
        {currentView === 'milestones' && (
          <MilestonesView
            milestones={milestones.map((m) => ({
              ...m,
              taskCount: Math.floor(Math.random() * 10) + 1,
            }))}
            onSelectMilestone={handleSelectMilestone}
          />
        )}
        {currentView === 'timetracker' && <TimeTracker />}
      </div>
    </div>
  );
}

export default App;
