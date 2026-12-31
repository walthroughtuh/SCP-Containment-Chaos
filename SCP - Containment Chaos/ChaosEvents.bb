Global ChaosTimer#
Global ChaosTimerSet#
Global ChaosEventAmount%

Type ChaosEvent
	Field EventID%
	
	Field DisplayName$
	
	Field EventChance#
	Field EventTimer# ;In seconds
	Field CurrentEventTimer#
	Field hasTimer%
	
	Field SelectedEvent%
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
Global SpeededNPCs.ChaosEvent = NewChaosEvent(8, "Speeded NPCs", 15*(SelectedDifficulty\otherFactors + 1), 30)
Global TPtoPD.ChaosEvent = NewChaosEvent(9, "Teleport player to PD", 25)
Global TPtoStart.ChaosEvent = NewChaosEvent(9, "Teleport player to Start", 25)
Global BatRefill.ChaosEvent = NewChaosEvent(9, "Refill a random item with battery", 20)
Global NoTargetEvent.ChaosEvent = NewChaosEvent(9, "Put on SCP-268", 25, 60)
Global HealPlayer.ChaosEvent = NewChaosEvent(9, "Heal player's injuries", 10*(SelectedDifficulty\otherFactors + 1))

Function UpdateChaosEvents()
	If ChaosTimer <= 0 Then
		For e.ChaosEvent = Each ChaosEvent
			temp = Rand(1,ChaosEventAmount) ;Select a random event ID
			If e\EventID = temp Then ;Check if the current event's ID matches temp
				If e\EventChance > 1 Then ;Check if the event's chance is higher than 1
					If Rand(1,e\EventChance) = 1 And e\SelectedEvent <> True Then e\SelectedEvent = True : PlaySound_Strict(RadioBuzz) : ChaosTimer = ChaosTimerSet
					;If a random value between 1 and the event amount is equal to 1 and if it's not selected then change SelectedEvent to true and set the chaos timer to its set amount.
				ElseIf e\SelectedEvent <> True Then ;Initialize the event if the event chance equals 1 or lower and if the event is not selected yet
					e\SelectedEvent = True ;Change SelectedEvent to true
					PlaySound_Strict(RadioBuzz)
					ChaosTimer = ChaosTimerSet ;Set the chaos timer to its set amount.
					If e\hasTimer Then e\CurrentEventTimer = e\EventTimer
				Endif
			Endif
		Next
	Else
		ChaosTimer = ChaosTimer - FPSfactor ;Decrease the timer
	EndIf
	
	For e.ChaosEvent = Each ChaosEvent
		If e\SelectedEvent = True Then
			Select e\EventID
				Case Spawn096\EventID
					
				Case FakeDeath\EventID
			End Select
		Endif
	Next
End Function






