package edu.sjsu.cmpe172.starterdemo.service;

import edu.sjsu.cmpe172.starterdemo.model.AvailabilitySlot;
import edu.sjsu.cmpe172.starterdemo.repository.SlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SlotService {
    private final SlotRepository slotRepo;

    public SlotService(SlotRepository slotRepo) {
        this.slotRepo = slotRepo;
    }

    public List<AvailabilitySlot> getAvailableSlots(long providerId, String dateIso) {
        return slotRepo.findAvailableSlots(providerId, dateIso);
    }
}
