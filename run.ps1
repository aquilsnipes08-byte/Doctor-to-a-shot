param(
	[string] $mode
)

Set-Location ./bin
java Main $mode
Set-Location ..