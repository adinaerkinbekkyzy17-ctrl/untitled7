import java.util.ArrayList;
import java.util.List;

public class AgencyServiceImpl implements AgencyService {
    private List<Agency> agencies = new ArrayList<>();

    @Override
    public void addAgency(Agency agency) {
        agencies.add(agency);
        System.out.println("Agency added: " + agency.getName());
    }

    @Override
    public Agency getAgencyById(Long id) {
        for (Agency agency : agencies) {
            if (agency.getId() == id) {
                return agency;
            }
        }
        System.out.println("Agency not found with ID: " + id);
        return null;
    }

    @Override
    public List<Agency> getAllAgency() {
        return agencies;
    }

    @Override
    public void updateAgency(long id, Agency newAgency) {
        for (int i = 0; i < agencies.size(); i++) {
            if (agencies.get(i).getId() == id) {
                agencies.set(i, newAgency);
                System.out.println("Agency updated with ID: " + id);
                return;
            }
        }
        System.out.println("Agency not found for update with ID: " + id);
    }

    @Override
    public void deleteAgency(long id) {
        agencies.removeIf(agency -> agency.getId() == id);
        System.out.println("Agency deleted with ID: " + id);
    }
}
