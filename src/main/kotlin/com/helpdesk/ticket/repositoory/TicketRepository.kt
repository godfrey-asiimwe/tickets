package com.helpdesk.ticket.repositoory

import com.helpdesk.ticket.model.Ticket
import org.springframework.data.jpa.repository.JpaRepository

interface TicketRepository : JpaRepository<Ticket, Long> {
	fun findByEmailIgnoreCase(email: String): List<Ticket>
}
