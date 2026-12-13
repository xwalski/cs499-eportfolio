# cs499-eportfolio

<style>
  .tab-buttons {
    display: flex;
    border-bottom: 2px solid #d0d7de;
    gap: 4px;
  }
  .tab-btn {
    padding: 8px 16px;
    border: none;
    background: none;
    cursor: pointer;
    font-weight: 600;
    color: #57606a;
  }
  .tab-btn.active {
    color: #0969da;
    border-bottom: 2px solid #0969da;
    margin-bottom: -2px;
  }
  .tab-panel {
    display: none;
    padding: 16px 0;
  }
  .tab-panel.active {
    display: block;
  }
</style>

<div class="tab">
  <button class="tablinks" onclick="openTab(event, 'Artifact 1')">Artifact 1</button>
  <button class="tablinks" onclick="openTab(event, 'Artifact 2')">Artifact 2</button>
  <button class="tablinks" onclick="openTab(event, 'Artifact 3')">Artifact 3</button>
</div>

<div id="Artifact 1" class="tabcontent">
  <embed
      src="./ArtifactNarratives/XavierWalski_CS499-MilestoneTwo.pdf"
      type="application/pdf"
      width="100%"
      height="800px"
   />
</div>

<div id="Artifact 2" class="tabcontent">
  <embed
      src="./ArtifactNarratives/XavierWalski_CS499-MilestoneThree.pdf"
      type="application/pdf"
      width="100%"
      height="800px"
   />
</div>

<div id="Artifact 3" class="tabcontent">
  <embed
      src="./ArtifactNarratives/XavierWalski_CS499-MilestoneFour.pdf"
      type="application/pdf"
      width="100%"
      height="800px"
   />
</div>
