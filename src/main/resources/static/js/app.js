
// =====================================
// 1. Get HTML elements
// =====================================

// Project elements
const addProjectBtn = document.getElementById("add-project-btn");
const projectFormContainer = document.getElementById("project-form-container");
const cancelProjectBtn = document.getElementById("cancel-project-btn");
const projectForm = document.getElementById("project-form");

// Learning journal elements
const addLearningBtn = document.getElementById("add-learning-btn");


// =====================================
// 2. Project form visibility
// =====================================

addProjectBtn.addEventListener("click", function () {
    projectFormContainer.hidden = false;
});

cancelProjectBtn.addEventListener("click", function () {
    projectFormContainer.hidden = true;
    projectForm.reset();
});


// =====================================
// 3. Add a new project
// =====================================

projectForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const projectData = {
        title: document.getElementById("project-title").value,
        description: document.getElementById("project-description").value,
        techStack: document.getElementById("project-tech-stack").value,
        githubUrl: document.getElementById("project-github-url").value,
        status: document.getElementById("project-status").value
    };

    try {
        const response = await fetch("/api/projects", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(projectData)
        });

        if (!response.ok) {
            const errorMessage = await response.text();
            throw new Error(errorMessage || "Failed to save project");
        }

        projectForm.reset();
        projectFormContainer.hidden = true;

        await loadProjects();

        alert("Project saved successfully!");

    } catch (error) {
        console.error("Error saving project:", error);
        alert("Unable to save project: " + error.message);
    }
});


// =====================================
// 4. Load projects
// =====================================

async function loadProjects() {

    const projectList = document.getElementById("project-list");
    const projectCount = document.getElementById("project-count");

    try {

        const response = await fetch("/api/projects");

        if (!response.ok) {
            throw new Error("Failed to fetch projects");
        }

        const projects = await response.json();

        projectList.innerHTML = "";

        projectCount.textContent = projects.length;

        if (projects.length === 0) {
            projectList.innerHTML =
                '<p class="empty-state">No projects yet. Add your first project!</p>';
            return;
        }

        projects.forEach(project => {

            const card = document.createElement("div");
            card.className = "project-card";

            const title = document.createElement("h3");
            title.textContent = project.title;

            const description = document.createElement("p");
            description.textContent = project.description || "";

            const status = document.createElement("span");
            status.className = "project-status";
            status.textContent = project.status;

            const actions = document.createElement("div");
            actions.className = "project-actions";

            actions.appendChild(status);

            if (project.githubUrl) {

                const githubLink = document.createElement("a");

                githubLink.href = project.githubUrl;
                githubLink.textContent = "View on GitHub ↗";
                githubLink.target = "_blank";
                githubLink.rel = "noopener noreferrer";
                githubLink.className = "github-link";

                actions.appendChild(githubLink);
            }

            card.appendChild(title);
            card.appendChild(description);
            card.appendChild(actions);

            projectList.appendChild(card);
        });

    } catch (error) {

        console.error("Error loading projects:", error);

        projectList.textContent =
            "Unable to load projects. Please try again.";
    }
}


// =====================================
// 5. Learning journal
// =====================================

// New Entry button - temporary placeholder
addLearningBtn.addEventListener("click", function () {
    alert("The new journal writing page is coming next!");
});


// =====================================
// 6. Load learning entries
// =====================================

async function loadLearningEntries() {

    const learningList = document.getElementById("learning-list");
    const entryCount = document.getElementById("entry-count");

    try {

        const response = await fetch("/api/learning-entries");

        if (!response.ok) {
            throw new Error("Failed to fetch learning entries");
        }

        const entries = await response.json();

        learningList.innerHTML = "";

        entryCount.textContent = entries.length;

        if (entries.length === 0) {
            learningList.innerHTML =
                '<p class="empty-state">No journal entries yet. Your learning journey starts here!</p>';
            return;
        }

        entries.forEach(entry => {

            // Create journal card
            const card = document.createElement("article");
            card.className = "learning-card";

            // Learning date
            const date = document.createElement("span");
            date.className = "learning-date";
            date.textContent = entry.learningDate || "";

            // Entry title
            const title = document.createElement("h3");
            title.textContent = entry.title;

            // Learning preview
            const preview = document.createElement("p");

            const learnedText = entry.learned || "";
            preview.textContent =
                learnedText.length > 150
                    ? learnedText.substring(0, 150) + "..."
                    : learnedText;

            // Topic
            const topic = document.createElement("span");
            topic.className = "learning-topic";
            topic.textContent = entry.topic || "Learning";

            // Read more
            const readMore = document.createElement("span");
            readMore.className = "read-entry";
            readMore.textContent = "Read full entry →";

            card.appendChild(date);
            card.appendChild(title);
            card.appendChild(preview);
            card.appendChild(topic);
            card.appendChild(readMore);

            learningList.appendChild(card);
        });

    } catch (error) {

        console.error("Error loading learning entries:", error);

        learningList.textContent =
            "Unable to load learning entries. Please try again.";
    }
}


// =====================================
// 7. Initial page loading
// =====================================

loadProjects();
loadLearningEntries();
