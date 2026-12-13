
<style>
  .tab-buttons button { padding: 8px 16px; cursor: pointer; }
  .tab-buttons button.active { font-weight: bold; background: #ddd; }
  .tab-panel { display: none; padding: 16px; border: 1px solid #ccc; }
  .tab-panel.active { display: block; }
</style>

<div class="tab-buttons">
  <button class="active" onclick="openTab(event, 'panel1')">Tab 1</button>
  <button onclick="openTab(event, 'panel2')">Tab 2</button>
</div>

<div id="panel1" class="tab-panel active">Content for Tab 1</div>
<div id="panel2" class="tab-panel">Content for Tab 2</div>

<script>
  function openTab(evt, panelId) {
    document.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
    document.querySelectorAll('.tab-buttons button').forEach(b => b.classList.remove('active'));
    document.getElementById(panelId).classList.add('active');
    evt.currentTarget.classList.add('active');
  }
</script>


## Artifact Narrative

<embed
      src="./ArtifactNarratives/XavierWalski_CS499-MilestoneTwo.pdf"
      type="application/pdf"
      width="100%"
      height="800px"
   />

## Original Artifact
<script src="https://gist.github.com/xwalski/b68d9b6ec26d9d00d417d96da05a1a65.js"></script>

## Enhanced Artifact
<script src="https://gist.github.com/xwalski/818afb96072151ef7e6a325e0cb76b4d.js"></script>
