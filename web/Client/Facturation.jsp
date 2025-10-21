<%-- 
    Document   : Facturation
    Created on : 18 janv. 2023, 16:44:09
    Author     : Mendrika
--%>

<%@page import="dao.Employer"%>
<%@page import="dao.Service"%>
<%@page import="java.util.List"%>
<%@page import="dao.Materiel"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>
<% String matt=(String) request.getAttribute("id"); %>
<% List<Employer> emp=(List<Employer>) request.getAttribute("employer"); %>
<% List<Materiel> mat=(List<Materiel>) request.getAttribute("materiel"); %>
<% List<Service> mata=(List<Service>) request.getAttribute("service"); %>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Page /</span> de Facturation</h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
              <h5 class="card-header">Employer</h5>
              <form action="" method="POST">
                <input type="hidden" name="client" value=<% out.println(matt); %>>
                  <div class="row">
                    <div class="col-md-10" id="bal"> 
                        <div id="retour">
                            <div class="row">                                
                                <div class="col-md-4 offset-1">
                                    <select class="form-select"  name="employer">
                                        <option>NOM EMPLOYER</option>
                                        <% for(int i=0;i<emp.size();i++){ %>
                                        <option value=<% out.println(emp.get(i).getId()); %>><% out.println(emp.get(i).getNom()); %></option>
                                        <% } %>
                                    </select>
                                </div>
                                <div class="col-md-2">
                                </div>
                                    <br>
                                <div class="col-md-4">
                                    <input class="form-control" placeholder="durrer" type="time" name="durre">
                                </div>
                            </div>
                            <div class="col-md-2">
                            </div>
                        </div>
                    </div>
                    <div class="col-md-2">
                        <button class="btn btn-secondary" onclick="doubler()" type="button"> Ajouter</button>
                    </div>
                </div>                            
                <br>
                <b style="margin-bottom: 40px;margin-left: 20px;">Materiel Utiliser :</b><br>                    
                <div class="row"><br/>
                        <% for(int i=0;i<mat.size();i++){%>
                        <div class="col-md-2 offset-1">                        
                            <small> <% out.println(mat.get(i).getNom());%></small   >
                            <input type="checkbox" name="materiel" value=<% out.println(mat.get(i).getId());%> />                    
                        </div>
                        <% }%>
                </div>
                <br>
                <b style="margin-bottom: 40px;margin-left: 20px;">Traitement Utiliser :</b><br>   
                    <div class="row">
                        <div class="col-md-3 offset-1">
                            <select class="form-select"  name="traitement">
                                <option>TRAITEMENT</option>
                              <% for(int i=0;i<mata.size();i++){%>
                              <option value=<% out.println(mata.get(i).getId()); %>><% out.println(mata.get(i).getNom()); %></option>
                              <% }%>
                            </select>
                        </div>
                        <div class="col-md-8">
                        </div>
                    </div>
                    <br>
                <button style="margin-left: 60px" class="btn btn-primary">Facturer</button>
              </form>
                <%
                    if((request.getAttribute("message"))!=null){
                        out.println("<b style=\"margin-left: 60px\">"+request.getAttribute("message")+"</b>");
                    }
                %>
            </div>
        </div>
        <script>
            function doubler(){
                document.getElementById("bal").innerHTML+="<br>"+document.getElementById("retour").innerHTML;                
            }
        </script>
<%@include file="../footer.jsp" %>

