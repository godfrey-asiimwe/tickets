package com.helpdesk.ticket.services

import com.helpdesk.ticket.DTO.CreateTicketRequest
import com.helpdesk.ticket.DTO.TicketResponse
import com.helpdesk.ticket.DTO.UpdateTicketStatusRequest
import com.helpdesk.ticket.model.Ticket
import com.helpdesk.ticket.repositoory.TicketRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class TicketService(
	private val ticketRepository: TicketRepository
) {
	fun createTicket(request: CreateTicketRequest): TicketResponse {
		val ticket = Ticket(
			fullName = requireText(request.fullName, "fullName"),
			email = requireEmail(request.email),
			department = requireText(request.department, "department"),
			issueTitle = requireText(request.issueTitle, "issueTitle"),
			issueDescription = requireText(request.issueDescription, "issueDescription"),
			priority = request.priority ?: badRequest("priority is required")
		)

		return TicketResponse.from(ticketRepository.save(ticket))
	}

	fun getAllTickets(): List<TicketResponse> =
		ticketRepository.findAll().map(TicketResponse::from)

	fun getTicketsByEmail(email: String): List<TicketResponse> =
		ticketRepository.findByEmailIgnoreCase(requireEmail(email)).map(TicketResponse::from)

	fun updateTicketStatus(id: Long, request: UpdateTicketStatusRequest): TicketResponse {
		val ticket = ticketRepository.findById(id)
			.orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket with id $id was not found") }

		ticket.status = request.status ?: badRequest("status is required")

		return TicketResponse.from(ticketRepository.save(ticket))
	}

	private fun requireText(value: String?, fieldName: String): String {
		val trimmed = value?.trim()
		if (trimmed.isNullOrEmpty()) {
			badRequest("$fieldName is required")
		}
		return trimmed
	}

	private fun requireEmail(value: String?): String {
		val email = requireText(value, "email")
		if (!EMAIL_REGEX.matches(email)) {
			badRequest("email format is invalid")
		}
		return email
	}

	private fun badRequest(message: String): Nothing =
		throw ResponseStatusException(HttpStatus.BAD_REQUEST, message)

	companion object {
		private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
	}
}
