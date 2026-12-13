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

<html>
	<head>
	</head>
	<style>
	 .tabs {
			 display: none;
			 width: 400px;
			 height: 200px;
			 border: 1px solid #000;
			 padding: 20px;
	 }
	 input {
			display: none;
	 } 
	 .tab-label {
			 border: 1px solid #000;
			 cursor: pointer;
			 padding: 4px;
			 display: inline-block;
			 margin-bottom: -1px;
	 }
	 #tab1:checked ~ .tab1-content,
	 #tab2:checked ~ .tab2-content {
			 display: block;
	 }
	 #tab1:checked ~ .tab1-label,
	 #tab2:checked ~ .tab2-label {
			 background: red;
	 }

	 .btn {
			 background: lightgrey;
			 padding: 4px;
			 cursor: pointer;
			 border: 1px solid #000;
	 }
	</style>
	<body>
		<h1>Hello</h1>
		<input id="tab1" name="tabs" value="tab1" type="radio" />
		<label for="tab1" class="tab-label tab1-label">Tab 1</label>
		
		<input id="tab2" name="tabs" value="tab1" type="radio" />
		<label for="tab2" class="tab-label tab2-label">Tab 2</label>

		<div class="tabs tab1-content">
			Tab 1 Test

			<label for="tab2" class="btn">Original Artifact</label>
		</div>
		
		<div class="tabs tab2-content">
			Tab 2 Test
			<label for="tab1" class="btn">Enhanced Artifact</label>
		</div>
	</body>
</html>
