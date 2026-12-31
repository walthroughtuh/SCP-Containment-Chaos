;Chaos Events made by walter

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

Global Spawn096.ChaosEvent = NewChaosEvent(1, "Spawn in SCP-096", 10*(SelectedDifficulty\otherFactors + 1), 120)
Global FakeDeath.ChaosEvent = NewChaosEvent(2, "Death", 3)
Global Australia.ChaosEvent = NewChaosEvent(3, "Australia", 3, 15)
Global InvertControls.ChaosEvent = NewChaosEvent(4, "Invert controls", 3, 15)
Global LightsOut.ChaosEvent = NewChaosEvent(5, "Lights Out", 5, 30)
Global Death.ChaosEvent = NewChaosEvent(6, "Death", 5*(SelectedDifficulty\otherFactors + 1))
Global wow173.ChaosEvent = NewChaosEvent(7, "Unfair and fair 173", 5*(SelectedDifficulty\otherFactors + 1), 60)
Global SpeededNPCs.ChaosEvent = NewChaosEvent(8, "Speeded NPCs", 15*(SelectedDifficulty\otherFactors + 1), 30)
Global TPtoPD.ChaosEvent = NewChaosEvent(9, "Teleport player to PD", 25)
Global TPtoStart.ChaosEvent = NewChaosEvent(10, "Teleport player to Start", 25)
Global BatRefill.ChaosEvent = NewChaosEvent(11, "Refill a random item with battery", 20)
Global NoTargetEvent.ChaosEvent = NewChaosEvent(12, "Put on SCP-268", 25, 60)
Global HealPlayer.ChaosEvent = NewChaosEvent(13, "Heal player", 10*(SelectedDifficulty\otherFactors + 1))
Global DmgPlayer.ChaosEvent = NewChaosEvent(14, "Damage player", 10*(SelectedDifficulty\otherFactors + 1))
Global Spawn106.ChaosEvent = NewChaosEvent(15, "Spawn in SCP-106", 15)
Global GiantHUD.ChaosEvent = NewChaosEvent(16, "Giant HUD", 3)
Global SpinningNPCs.ChaosEvent = NewChaosEvent(17, "Spinning NPCs", 1, 30)
Global SCP005.ChaosEvent = NewChaosEvent(18, "Open every door the player is closest to", 1, 15)
Global JORGE.ChaosEvent = NewChaosEvent(19, "JORGE", 500, 120)
Global Spawn173J.ChaosEvent = NewChaosEvent(20, "Spawn in SCP-173-J", 15, 120)
Global SCP420J.ChaosEvent = NewChaosEvent(21, "High rgubhtehyh", 1, 30)
Global SpawnGrd.ChaosEvent = NewChaosEvent(22, "Spawn in a hostile guard", 25, 30)
Global Spawn2536.ChaosEvent = NewChaosEvent(23, "Spawn in SCP-2536", 25)
Global Spawn0081.ChaosEvent = NewChaosEvent(24, "Spawn in a SCP-008-1 instance", 20)
Global Spawn0492.ChaosEvent = NewChaosEvent(25, "Spawn in a SCP-049-2 instance", 5)
Global SpawnNTF.ChaosEvent = NewChaosEvent(26, "Spawn in an NTF unit", 25, 30)
Global Spawn049.ChaosEvent = NewChaosEvent(27, "Spawn in SCP-049", 5, 120)
Global Spawn966.ChaosEvent = NewChaosEvent(28, "Spawn in SCP-966", 1, 240)
Global Spawn999.ChaosEvent = NewChaosEvent(29, "Spawn in SCP-999", 30)
Global Spawn14991.ChaosEvent = NewChaosEvent(30, "Spawn in a SCP-1499-1 instance", 15)
Global SpawnCI.ChaosEvent = NewChaosEvent(31, "Spawn in a Chaos Insurgent", 25, 30)
Global TPtpSCPCC.ChaosEvent = NewChaosEvent(32, "Teleport to a random SCP chamber", 25)
Global Gift.ChaosEvent = NewChaosEvent(33, "Give a random gift to the player", 25)
Global NoSave.ChaosEvent = NewChaosEvent(34, "Disable saving", 3, 30)

Const ChaosEventMaxAmount% = 99
Global ChaosNPC.NPCs[ChaosEventMaxAmount]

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
					If e\hasTimer Then e\CurrentEventTimer = 70*e\EventTimer
				Endif
			Endif
		Next
	Else
		ChaosTimer = ChaosTimer - FPSfactor ;Decrease the timer
	EndIf
	
	For e.ChaosEvent = Each ChaosEvent
		If e\SelectedEvent = True Then
			If e\CurrentEventTimer <= 0 And e\hasTimer Then e\SelectedEvent = False : ChaosNPC[e\EventID] = Null : Return Else e\CurrentEventTimer = e\CurrentEventTimer - FPSfactor
			Select e\EventID
				Case Spawn096\EventID
					If ChaosNPC[e\EventID] = Null Then
						ChaosNPC[e\EventID] = CreateNPC(NPCtype096, EntityX(Collider), EntityY(Collider), EntityZ(Collider))
						ChaosNPC[e\EventID]\State = 6
						ChaosNPC[e\EventID]\State3 = -1
					EndIf
				Case FakeDeath\EventID
					
			End Select
		Endif
	Next
End Function






