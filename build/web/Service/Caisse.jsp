<%-- 
    Document   : Caisse
    Created on : 9 févr. 2023, 08:35:07
    Author     : Mendrika
--%>

<%@page import="java.util.List"%>
<%@page import="dao.Charge"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>
    <% List<Charge> informa=(List<Charge>) request.getAttribute("charge"); %>
    <% List<Charge> liste_benefice=(List<Charge>) request.getAttribute("liste_benefice"); %>
    <% List<Charge> liste_charge=(List<Charge>) request.getAttribute("liste_charge"); %>
    <% double informaa=(double) request.getAttribute("recette"); %>
    <% double informaaa=(double) request.getAttribute("caisse"); %>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Tables /</span> Basic Tables</h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
            <h5 class="card-header">Liste Service</h5>
            <div class="row">                  
                <div class="col-md-4 offset-4">                
                <form action="" method="POST">
                    Charge : <select class="form-select" name="id">
                        <% for(int i=0;i<informa.size();i++){ %>
                        <option value=<%=informa.get(i).getId() %>><%=informa.get(i).getNom()%></option>
                        <% } %>
                    </select><br>
                    Valeur : <input type="text" class="form-control" name="montant" /><br>
                    <button class="btn btn-primary" >INSERER</button><br><br>
                    <b>Somme recette : <% out.println(informaa); %></b><br>
                    <b>Depense caisse : <% out.println(informaaa); %></b><br>
                    <b>Reste caisse : <% out.println(informaa-informaaa); %></b>
                </form>
                </div>
            </div>
            <div class="row">
                <div class="col-md-6">                    
                    Benefice
                    <div class="table-responsive text-nowrap">
                        <table class="table">
                            <tr>
                                <th>Montant</th>
                                <th>Date</th>
                            </tr>
                            <% for(int i=0;i<liste_benefice.size();i++){ %>
                            <tr>
                                <td> <% out.println(liste_benefice.get(i).getMontant()); %> </td>
                                <td> <% out.println(liste_benefice.get(i).getDate()); %> </td>
                            </tr>
                            <% } %>
                        </table>
                    </div>
                </div>
                <div class="col-md-6">
                    Charge
                    <div class="table-responsive text-nowrap">
                        <table class="table">
                            <tr>
                                <th>Montant</th>
                                <th>Date</th>
                            </tr>
                            <% for(int i=0;i<liste_charge.size();i++){ %>
                            <tr>
                                <td> <% out.println(liste_charge.get(i).getMontant()); %> </td>
                                <td> <% out.println(liste_charge.get(i).getDate()); %> </td> 
                            </tr>
                            <% } %>
                        </table>
                    </div>                    
                </div>
            </div>
            </div>
        </div>
<%@include file="../footer.jsp" %>