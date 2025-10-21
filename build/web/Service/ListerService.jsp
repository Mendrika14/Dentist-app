<%-- 
    Document   : ListerService
    Created on : 18 janv. 2023, 21:05:52
    Author     : Mendrika
--%>
<%@page import="dao.Service"%>
<%@page import="dao.Client"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>


<%@page import="dao.Employer"%>
<%@page import="java.util.List"%>
<%

    List<Service> informa=(List<Service>) request.getAttribute("service");
%>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Tables /</span> Basic Tables</h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
              <h5 class="card-header">Liste Service</h5>
              <div class="table-responsive text-nowrap">
                <table class="table">
                    <tr>
                        <th>Nom</th>
                        <th>Cout Personnel</th>
                        <th>Cout Materiel</th>
                        <th>Marge Benficiere</th>
                        <th>Tarifs Total</th>
                        <th>Changer</th>
                    </tr>
                    <% for(int i=0;i<informa.size();i++){ %>
                    <tr>
                        <td><% out.println(informa.get(i).getNom()); %></td>
                        <td><% out.println(String.format("%,.2f",informa.get(i).getCout_employer())); %></td>
                        <td><% out.println(String.format("%,.2f",informa.get(i).getCout_materiel())); %></td>
                        <td><% out.println(String.format("%,.2f",informa.get(i).getPourcentage())); %>%</td>
                        <td><% out.println(String.format("%,.2f",informa.get(i).getCout_moyenne()*(1+(informa.get(i).getPourcentage()/100)))); %></td>
                        <td><a href=<% out.println("/Dentist/Service/UpdateService?id="+informa.get(i).getId()); %>>Changer</a></td>
                    </tr>
                    <% } %>
                </table>
                </div>
            </div>
        </div>
    <br>
    <br>
<%@include file="../footer.jsp" %>

