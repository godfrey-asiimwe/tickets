package com.helpdesk.ticket.DTO

import com.helpdesk.ticket.model.TicketStatus

data class UpdateTicketStatusRequest(
	val status: TicketStatus?
)
