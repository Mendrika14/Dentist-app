<%-- 
    Document   : UpdateService
    Created on : 22 janv. 2023, 11:08:13
    Author     : Mendrika
--%>

<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>


<%@page import="dao.Employer"%>
<%@page import="java.util.List"%>
<%

%>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Tables /</span> Basic Tables</h4>
          <!-- Basic Bootstrap Table -->
                <div class="card">
                <form style="margin-left: 400px;"  action="" method="POST">                    
                <h5 class="card-header">Changer valeur</h5>
                    <div class="row">
                        <div class="col-md-6">
                          <div class="card mb-4">
                            <h5 class="card-header"></h5>
                            <div class="card-body">
                              <div>
                                <input
                                  type="hidden"
                                  name="id"
                                  value=<% out.println(request.getAttribute("id")); %>
                                />
                              </div>
                                <br>
                              <div>
                                <label for="defaultFormControlInput" class="form-label">Valeur</label>
                                <input
                                  type="text"
                                  class="form-control"
                                  name="valeur"
                                  placeholder="XX %"
                                  aria-describedby="defaultFormControlHelp"
                                />
                              </div>
                                <br>
                                <%
                                    if((request.getAttribute("message"))!=null){
                                        out.println(request.getAttribute("message"));
                                    }
                                %>
                                <br>
                                <div class="mb-1">
                                  <button class="btn btn-primary " >Changer</button>
                                  <a class="btn btn-secondary" href="/Dentist/Service/ListerService" >Retour</a>
                                </div>                                
                          </div>
                        </div>
                    </div>                    
                </div>
            </form>
                    </div>
            </div>
        </div>
    <br>
    <br>
<%@include file="../footer.jsp" %>
