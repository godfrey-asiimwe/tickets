package com.helpdesk.ticket.DTO

import com.helpdesk.ticket.model.Ticket
import com.helpdesk.ticket.model.TicketPriority
import com.helpdesk.ticket.model.TicketStatus
import java.time.LocalDateTime

data class TicketResponse(
	val id: Long?,
	val fullName: String,
	val email: String,
	val department: String,
	val issueTitle: String,
	val issueDescription: String,
	val priority: TicketPriority,
	val status: TicketStatus,
	val createdAt: LocalDateTime?
) {
	companion object {
		fun from(ticket: Ticket) = TicketResponse(
			id = ticket.id,
			fullName = ticket.fullName,
			email = ticket.email,
			department = ticket.department,
			issueTitle = ticket.issueTitle,
			issueDescription = ticket.issueDescription,
			priority = ticket.priority,
			status = ticket.status,
			createdAt = ticket.createdAt
		)
	}
}
