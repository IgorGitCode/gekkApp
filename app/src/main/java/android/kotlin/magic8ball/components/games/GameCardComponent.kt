package android.kotlin.magic8ball.components.games

fun GameCardComponent(
    game: Game,
    onDelete: (Game) -> Unit,
    onEdit: (Game) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = { }
                onLongClick = { expanded = true}
            ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = game.name,
                style = MaterialTheme.typographt.titleMedium.copy(fontSize = 18.sp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text("Played: ${game.played}")
            Text("Playing: ${game.playing}")
            Text("Date: ${game.date}")
        }
    }

    DropDownMenu(
        expanded = expanded,
        onDismissRequest = { expaneded = false }
    ) {
        DropDownMenuItem(
            text = { Text("Edit") },
            onClick = {
                expanded = false
                onEdit(game)
            }
        )
        DropDownMenuItem(
            text = { Text("Delete") },
            onClick = {
                expanded = false
                onDelete(game)
            }
        )
    }
}