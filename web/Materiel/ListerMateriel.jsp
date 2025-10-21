<%@page import="dao.Materiel"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>


<%@page import="dao.Employer"%>
<%@page import="java.util.List"%>
        <%

            List<Materiel> informa=(List<Materiel>) request.getAttribute("service");
        %>
        <form action="" method="POST">
            <select class="form-select" name="id">
                <% for(int i=0;i<informa.size();i++){ %>
                <option value=<%=informa.get(i).getId() %>><%=informa.get(i).getNom()%></option>
                <% } %>
            </select>
            <button class="btn-primary" >RECHERCHER</button>
        </form>
                <div class="container-xxl flex-grow-1 container-p-y">
                  <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Bonjour /</span> Mr Admin</h4>
                  <!-- Basic Bootstrap Table -->
                    <div class="card">
                      <h5 class="card-header">Liste Materiel</h5>
                      <div class="table-responsive text-nowrap">
                        <table class="table">
                            <tr>
                                <th>Nom</th>
                                <th>Prix Achat</th>
                                <th>Prix Conseiller</th>
                                <th>Quantite</th>
                                <th>Marge Benefice</th>
                                <th>Benefice Total</th>
                            </tr>
                            <% for(int i=0;i<informa.size();i++){ 
                                   if(informa.get(i).getId()==Integer.parseInt(request.getParameter("id"))){
                              %>
                            <tr>
                                <td><% out.println(informa.get(i).getNom()); %></td>
                                <td><% out.println(String.format("%,.2f",informa.get(i).getMontant())); %></td>                                
                                <td><% out.println(String.format("%,.2f",informa.get(i).getPrix_conseiller())); %></td>                                
                                <td><% out.println(informa.get(i).getQuantite()); %></td>                                
                                <td><% out.println(String.format("%,.2f",informa.get(i).getMarge())); %>%</td>                                
                                <td><% out.println(String.format("%,.2f",informa.get(i).getBenefice()*informa.get(i).getQuantite())); %></td>                                
                            </tr>
                                <% }
                            }%>
                        </table>
                        </div>
                    </div>
                </div>
                  <br>
                  <br>
            <%@include file="../footer.jsp" %>
