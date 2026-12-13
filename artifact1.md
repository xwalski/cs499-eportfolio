
<style>
  .tab-buttons button { padding: 8px 16px; cursor: pointer; }
  .tab-buttons button.active { font-weight: bold; background: #ddd; }
  .tab-panel { display: none; padding: 16px; border: 1px solid #ccc; }
  .tab-panel.active { display: block; }
</style>

<div class="tab-buttons">
  
  <button class="active" onclick="openTab(event, 'panel1')">
    Artifact Narrative
  </button>
  
  <button onclick="openTab(event, 'panel2')">
    Original Artifact
  </button>
  
  <button onclick="openTab(event, 'panel3')">
    Enhanced Artifact
  </button>
  
</div>

<div id="panel1" class="tab-panel active">
  ## Artifact Narrative
      <embed
        src="./ArtifactNarratives/XavierWalski_CS499-MilestoneTwo.pdf"
        type="application/pdf"
        width="100%"
        height="800px"
     />
</div>

<div id="panel2" class="tab-panel">
  ## Original Artifact
      <script src="https://gist.github.com/xwalski/b68d9b6ec26d9d00d417d96da05a1a65.js"></script>
</div>

<div id="panel3" class="tab-panel">
  ## Enhanced Artifact
      <script src="https://gist.github.com/xwalski/818afb96072151ef7e6a325e0cb76b4d.js"></script>
</div>

<script>
  function openTab(evt, panelId) {
    document.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
    document.querySelectorAll('.tab-buttons button').forEach(b => b.classList.remove('active'));
    document.getElementById(panelId).classList.add('active');
    evt.currentTarget.classList.add('active');
  }
</script>
