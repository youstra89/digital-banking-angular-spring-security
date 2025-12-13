package ci.youstra.digitalbanking.dtos.dashboad;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardStats {
    private Integer totalClients;
    private Integer accountCountCA;
    private Double totalComptesCA;
    private Integer accountCountSA;
    private Double totalComptesSA;
    private Integer countOperations;
    private Double totalOperations;
    private Double totalCash;
}
