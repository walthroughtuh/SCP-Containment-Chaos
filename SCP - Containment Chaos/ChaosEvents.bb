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
Global FakeDeath.ChaosEvent = NewChaosEvent(2, "Death", 3, 5)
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
Global TPtoSCPCC.ChaosEvent = NewChaosEvent(32, "Teleport to a random SCP chamber", 25)
Global Gift.ChaosEvent = NewChaosEvent(33, "Give a random gift to the player", 25)
Global NoSave.ChaosEvent = NewChaosEvent(34, "Disable saving", 3, 30)

Const ChaosEventMaxAmount% = 99
Global ChaosNPC.NPCs[ChaosEventMaxAmount]
Global ChaosVars[ChaosEventMaxAmount]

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
			If e\CurrentEventTimer <= 0 And e\hasTimer Then
				e\SelectedEvent = False
				ChaosVars[e\EventID] = -1
				If ChaosNPC[e\EventID]<>Null Then RemoveNPC(ChaosNPC[e\EventID])
				Return
			Else
				e\CurrentEventTimer = e\CurrentEventTimer - FPSfactor
			EndIf
			
			Select e\EventID
				Case Spawn096\EventID
					If ChaosNPC[e\EventID] = Null Then
						ChaosNPC[e\EventID] = CreateNPC(NPCtype096, EntityX(Collider), EntityY(Collider), EntityZ(Collider))
						ChaosNPC[e\EventID]\State = 6
						ChaosNPC[e\EventID]\State3 = -1
					EndIf
				Case FakeDeath\EventID
					If ChaosVars[e\EventID] = -1 Then ChaosVars[e\EventID] = Rand(0,1)
					If CollidedFloor = True Then
						HeadDropSpeed# = 0
					Else
						
						If ChaosVars[e\EventID] = 0 Then
							MoveEntity Head, 0, 0, HeadDropSpeed
							RotateEntity(Head, CurveAngle(-90.0, EntityPitch(Head), 20.0), EntityYaw(Head), EntityRoll(Head))
							RotateEntity(Camera, CurveAngle(EntityPitch(Head) - 40.0, EntityPitch(Camera), 40.0), EntityYaw(Camera), EntityRoll(Camera))
						Else
							MoveEntity Head, 0, 0, -HeadDropSpeed
							RotateEntity(Head, CurveAngle(90.0, EntityPitch(Head), 20.0), EntityYaw(Head), EntityRoll(Head))
							RotateEntity(Camera, CurveAngle(EntityPitch(Head) + 40.0, EntityPitch(Camera), 40.0), EntityYaw(Camera), EntityRoll(Camera))
						EndIf
					EndIf
				Case Australia\EventID
					RotateEntity(Camera, EntityPitch(Camera), EntityYaw(Camera), EntityRoll(Camera) + 180)
				Case InvertControls\EventID
					If e\CurrentEventTimer>100 Then InvertMouse = True Else InvertMouse = False
				Case LightsOut\EventID
					darkA = 1.0
				Case Death\EventID
					Kill()
					e\SelectedEvent = False
				Case wow173\EventID
					ChaosVars[e\EventID] = True
				Case SpeededNPCs\EventID
					For n.NPCs = Each NPCs
						If ChaosVars[e\EventID] = -1 Then ChaosVars[e\EventID] = n\CurrSpeed * 2
						n\CurrSpeed = ChaosVars[e\EventID]
					Next
				Case TPtoPD\EventID
					MoveToPocketDimension()
					e\SelectedEvent = False
				Case TPtoStart\EventID
					For r.Rooms = Each Rooms
						If r\RoomTemplate\Name = "start" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
					Next
					e\SelectedEvent = False
				Case BatRefill\EventID
					e\SelectedEvent = False
				Case NoTargetEvent\EventID
					If e\CurrentEventTimer>100 Then NoTarget = True Else NoTarget = False
				Case HealPlayer\EventID
					If Injuries<>0 Then Injuries = Injuries - Rand(5,15)
				Case DmgPlayer\EventID
				Case Spawn106\EventID
					Curr106\State = 200
					e\SelectedEvent = False
				Case GiantHUD\EventID
				Case SpinningNPCs\EventID
				Case SCP005\EventID
				Case JORGE\EventID
				Case Spawn173J\EventID
				Case SCP420J\EventID
				Case SpawnGrd\EventID
				Case Spawn2536\EventID
					e\SelectedEvent = False
				Case Spawn0081\EventID
					e\SelectedEvent = False
				Case Spawn0492\EventID
					e\SelectedEvent = False
				Case SpawnNTF\EventID
				Case Spawn049\EventID
					If ChaosNPC[e\EventID] = Null Then
						ChaosNPC[e\EventID] = CreateNPC(NPCtype049, EntityX(Collider), EntityY(Collider), EntityZ(Collider))
						ChaosNPC[e\EventID]\State = 1
					EndIf
				Case Spawn966\EventID
					If ChaosNPC[e\EventID] = Null Then
						ChaosNPC[e\EventID] = CreateNPC(NPCtype966, EntityX(Collider), EntityY(Collider), EntityZ(Collider))
					EndIf
				Case Spawn999\EventID
					CreateNPC(NPCtype999, EntityX(Collider), EntityY(Collider), EntityZ(Collider))
					e\SelectedEvent = False
				Case Spawn14991\EventID
					CreateNPC(NPCtype1499, EntityX(Collider), EntityY(Collider), EntityZ(Collider))
					e\SelectedEvent = False
				Case SpawnCI\EventID
				Case TPtoSCPCC\EventID
					Select PlayerZone
						Case 0
							Select Rand(1,10)
								Case 1
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room2scps" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 2
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room2scps2" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 3
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "914" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 4
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "roompj" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 5
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room1162" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 6
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room1123" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 7
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room012" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 8
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "start" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 9
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room205" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 10
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room2storage" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
							End Select
						Case 1
							Select Rand(1,9)
								Case 1
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room049" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 2
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room106" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 3
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room008" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 4
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room035" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 5
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "coffin" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 6
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "testroom" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 7
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room079" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 8
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room513" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 9
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room966" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
							End Select
						Case 2
							Select Rand(1,2)
								Case 1
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room860" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
								Case 2
									For r.Rooms = Each Rooms
										If r\RoomTemplate\Name = "room2cafeteria" Then PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
									Next
							End Select
					End Select
					e\SelectedEvent = False
				Case Gift\EventID
					CreateItem("scp2536-1", EntityX(Collider), EntityY(Collider), EntityZ(Collider))
					e\SelectedEvent = False
				Case NoSave\EventID
					If e\CurrentEventTimer>100 Then CanSave = False Else CanSave = True
			End Select
		Endif
	Next
End Function






