package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.entity.AppointmentHistory;

public interface AppointmentHistoryRepository  extends JpaRepository<AppointmentHistory,Integer>{

}
