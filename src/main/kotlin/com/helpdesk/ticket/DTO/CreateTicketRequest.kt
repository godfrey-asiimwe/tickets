package com.helpdesk.ticket.DTO

import com.helpdesk.ticket.model.TicketPriority

data class CreateTicketRequest(
	val fullName: String?,
	val email: String?,
	val department: String?,
	val issueTitle: String?,
	val issueDescription: String?,
	val priority: TicketPriority?
)
