<%@page import="dao.Materiel"%>
<%@page import="dao.Service"%>
<%@page import="dao.Client"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>


<%@page import="dao.Employer"%>
<%@page import="java.util.List"%>
<%

    List<Service> informa=(List<Service>) request.getAttribute("service");
    List<Materiel> informaa=(List<Materiel>) request.getAttribute("materiel");
    double total=0;
%>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Tables /</span> Basic Tables</h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
              <h5 class="card-header"></h5>
              <div class="table-responsive text-nowrap">
                  <% if(request.getAttribute("message")!=null){ %>
                  <b><% out.println(request.getAttribute("message")); %></b>
                  <% } %>
                  <% if(informa!=null ){ %>
                  <% } %>
                <table class="table">
                    <tr>
                        <th>Identifiant</th>
                        <th>Nom</th>
                        <th>Prix Unitaire</th>
                        <th>Quantite</th>
                        <th>Remise</th>
                    </tr>
                    <% for(int i=0;i<informa.size();i++){ %>
                    <tr>
                        <% if(i==0){ %>
                        <td>Service </td>
                        <% }else{ %>
                        <td></td>
                        <% } %>
                        <td><% out.println(informa.get(i).getNom()); %></td>
                        <td><% out.println(informa.get(i).getCout_moyenne()); %></td>
                        <td></td>
                        <td><% out.println(informa.get(i).getRemise()); %></td>
                    </tr>
                    <% 
                        total+=informa.get(i).getQuantite()*informa.get(i).getCout_moyenne()*(1-(informa.get(i).getRemise()/100));
                    } %>
                    <% for(int i=0;i<informaa.size();i++){ %>
                    <tr>
                        <% if(i==0){ %>
                        <td>Materiel </td>
                        <% }else{ %>
                        <td></td>
                        <% } %>
                        <td><% out.println(informaa.get(i).getNom()); %></td>
                        <td><% out.println(informaa.get(i).getMontant()); %></td>
                        <td><% out.println(informaa.get(i).getQuantite()); %></td>
                        <td><% out.println(informaa.get(i).getRemise()); %></td>
                    </tr>
                    <% 
                        total+=informaa.get(i).getQuantite()*informaa.get(i).getMontant()*(1-(informaa.get(i).getRemise()/100));
                    } %>
                    <tr>                        
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td>Total: <% out.println(total); %>Ar</td>
                    </tr>
                </table>
                </div>
                    <form action="" method="post">
                        <input type="hidden" name="ida" value=<% out.println(informa.get(0).getId()); %> />
                        Montant: <input class="form-control" type="text" name="montant" />
                        <button class="btn btn-primary">Inserer</button>
                    </form>
                
            </div>
        </div>
          <br>
          <br>
    <%@include file="../footer.jsp" %>
