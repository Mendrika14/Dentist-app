<%-- 
    Document   : InsererEmployer
    Created on : 11 janv. 2023, 19:09:45
    Author     : Mendrika
--%>
<%@page import="dao.Materiel"%>
<%@page import="dao.Specialite"%>
<%@page import="dao.NiveauEtude"%>
<%@page import="java.util.List"%>
<%  
 
    List<Materiel> liste1=(List<Materiel>) request.getAttribute("specialite"); 
%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Bienvenue, </span>Mr Admin </h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">                  
                <h5 class="card-header">Inserer Materiel</h5>
                    <div class="row">
                        <form style="margin-left: 400px;"   action=""  method="POST">
                        <div class="col-md-6">
                          <div class="card mb-4" >
                            <h5 class="card-header"></h5>
                            <div class="card-body">

                                Materiel
                            <select class="form-select"  name="id">
                                <option>Materiel</option>
                              <% for(int i=0;i<liste1.size();i++){%>
                              <option value=<% out.println(liste1.get(i).getId()); %>><% out.println(liste1.get(i).getNom()); %></option>
                                  <% }%>
                                </select>
                                Quantite
                            <input type="number" class="form-control" name="quantite" id="number1" placeholder="quantite">
                                Prix
                            <input type="number" class="form-control" name="prix" id="text2" placeholder="prix"></br>
                            <div class="mb-3">
                              <button class="btn btn-primary d-grid w-100" >Inserer</button>
                            </div>                                

                          </div>
                                <%
                                    if((request.getAttribute("message"))!=null){
                                        out.println(request.getAttribute("message"));
                                    }
                                %>
                        </div>
                    </div>                    
                        </form>
                </div>
            </div>
        </div>
        <br>
        <br>
        <br>
<%@ include file="../footer.jsp" %>

