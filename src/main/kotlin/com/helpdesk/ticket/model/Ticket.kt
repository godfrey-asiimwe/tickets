package com.helpdesk.ticket.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.PrePersist
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "tickets")
class Ticket(
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	var id: Long? = null,

	@Column(nullable = false)
	var fullName: String = "",

	@Column(nullable = false)
	var email: String = "",

	@Column(nullable = false)
	var department: String = "",

	@Column(nullable = false)
	var issueTitle: String = "",

	@Column(nullable = false, columnDefinition = "TEXT")
	var issueDescription: String = "",

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	var priority: TicketPriority = TicketPriority.LOW,

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	var status: TicketStatus = TicketStatus.OPEN,

	@Column(nullable = false, updatable = false)
	var createdAt: LocalDateTime? = null
) {
	@PrePersist
	fun setCreatedAt() {
		if (createdAt == null) {
			createdAt = LocalDateTime.now()
		}
	}
}
