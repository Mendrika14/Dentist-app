<%-- 
    Document   : Caisse
    Created on : 9 févr. 2023, 08:35:07
    Author     : Mendrika
--%>

<%@page import="java.util.List"%>
<%@page import="dao.Charge"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Tables /</span> Basic Tables</h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
            <h5 class="card-header">Gestion Service</h5>
            <div class="row">                  
                <div class="col-md-4 offset-4">                
                <form action="" method="POST">
                    Receette Actuelle: <input type="text" class="form-control" name="recette" /><br>
                    Depense : <input type="text" class="form-control" name="depense" /><br>
                    <button class="btn btn-primary" >Voir report</button><br><br>
                    <% if(request.getAttribute("recette_actuelle")!=null){ %>
                    <b> Recette Ajourdh'hui <% out.println(request.getAttribute("recette_actuelle")); %></b><br>
                    <% } %>
                    <% if(request.getAttribute("caisse_actuelle")!=null){ %>
                    <b>Caisse Actuelle <% out.println(request.getAttribute("caisse_actuelle")); %></b>
                    <% } %>
                </form>
                </div>
            </div>
            </div>
            </div>
        </div>
<%@include file="../footer.jsp" %>