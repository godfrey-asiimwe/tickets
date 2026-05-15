package com.helpdesk.ticket.controller

import com.helpdesk.ticket.DTO.CreateTicketRequest
import com.helpdesk.ticket.DTO.TicketResponse
import com.helpdesk.ticket.DTO.UpdateTicketStatusRequest
import com.helpdesk.ticket.services.TicketService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/tickets")
class TicketController(
	private val ticketService: TicketService
) {
	@PostMapping
	fun createTicket(@RequestBody request: CreateTicketRequest): ResponseEntity<TicketResponse> =
		ResponseEntity.status(HttpStatus.CREATED).body(ticketService.createTicket(request))

	@GetMapping
	fun getAllTickets(): List<TicketResponse> =
		ticketService.getAllTickets()

	@GetMapping("/email/{email}")
	fun getTicketsByEmail(@PathVariable email: String): List<TicketResponse> =
		ticketService.getTicketsByEmail(email)

	@PutMapping("/{id}/status")
	fun updateTicketStatus(
		@PathVariable id: Long,
		@RequestBody request: UpdateTicketStatusRequest
	): TicketResponse =
		ticketService.updateTicketStatus(id, request)
}
