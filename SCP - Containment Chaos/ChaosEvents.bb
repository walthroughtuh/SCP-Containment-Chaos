Global ChaosTimer#
Global ChaosTimerSet#
Global ChaosEventAmount%

Type ChaosEvent
	Field EventID%
	
	Field DisplayName$
	
	Field EventChance#
	Field EventTimer# ;In seconds
	Field hasTimer%
End Type

Function NewChaosEvent.ChaosEvent(id%, displayname$, eventchance#, timer# = 0)
	ChaosEventAmount = ChaosEventAmount + 1
	
	Local e.ChaosEvent = New ChaosEvent
	e\EventID = id
	e\DisplayName = displayname
	e\EventChance = eventchance
	If timer<>0 Then e\EventTimer = timer : e\hasTimer = True Else e\EventTimer = timer : e\hasTimer = False
	Return e
End Function

Global Spawn096.ChaosEvent = NewChaosEvent(1, "Spawn 096", 10*(SelectedDifficulty\otherFactors + 1))
Global FakeDeath.ChaosEvent = NewChaosEvent(2, "Death", 3)
Global Australia.ChaosEvent = NewChaosEvent(3, "Australia", 3, 15)
Global InvertControls.ChaosEvent = NewChaosEvent(4, "Invert controls", 3, 15)
Global LightsOut.ChaosEvent = NewChaosEvent(5, "Lights Out", 5, 30)
Global Death.ChaosEvent = NewChaosEvent(6, "Death", 5*(SelectedDifficulty\otherFactors + 1))
Global wow173.ChaosEvent = NewChaosEvent(7, "Unfair and fair 173", 5*(SelectedDifficulty\otherFactors + 1), 60)

Function UpdateChaosEvents()
	If ChaosTimer > 0 Then ChaosTimer = ChaosTimer - FPSfactor Else InitChaosEvent(Rand(1,ChaosEventAmount)) : PlaySound_Strict(RadioBuzz) : ChaosTimer = ChaosTimerSet
End Function

Function InitChaosEvent(ChaosID%)
	Select ChaosID
		Case 1
			If SelectedDifficulty\permaDeath Then InitChaosEvent(Rand(1,ChaosEventAmount)) : Return
	End Select
End Function