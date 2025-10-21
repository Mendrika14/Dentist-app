<%@page import="dao.Client"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>


<%@page import="dao.Employer"%>
<%@page import="java.util.List"%>
<%

    List<Client> informa=(List<Client>) request.getAttribute("client");
%>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Tables /</span> Basic Tables</h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
              <h5 class="card-header">Liste Client</h5>
              <div class="table-responsive text-nowrap">
                <table class="table">
                    <tr>
                        <th>Identifiant</th>
                        <th>Nom</th>
                        <th>Prenom</th>
                        <th>Sexe</th>
                        <th>Societe</th>
                        <th>Date de naissance</th>
                    </tr>
                    <% for(int i=0;i<informa.size();i++){ %>
                    <tr>
                        <td><% out.println("CLI"+informa.get(i).getId()); %></td>
                        <td><% out.println(informa.get(i).getNom()); %></td>
                        <td><% out.println(informa.get(i).getPrenom()); %></td>
                        <td><% out.println(informa.get(i).getSexe().getNom()); %></td>
                        <td><% out.println(informa.get(i).getSociete().getNom()); %></td>
                        <td><% out.println(informa.get(i).getDate()); %></td>
                        <td><a href=<% out.println("/Dentist/Client/Facturation?id="+informa.get(i).getId()); %>>Facturer</a></td>
                        <td><a href=<% out.println("/Dentist/Client/ListeDate?id="+informa.get(i).getId()); %>>Payer une facture</a></td>

                    </tr>
                    <% } %>
                </table>
                </div>
            </div>
        </div>
          <br>
          <br>
    <%@include file="../footer.jsp" %>
