<%-- 
    Document   : InsererEmployer
    Created on : 11 janv. 2023, 19:09:45
    Author     : Mendrika
--%>
<%@page import="dao.Specialite"%>
<%@page import="dao.NiveauEtude"%>
<%@page import="java.util.List"%>
<%  

    List<NiveauEtude> liste2=(List<NiveauEtude>) request.getAttribute("niveauetude"); 
    List<Specialite> liste1=(List<Specialite>) request.getAttribute("specialite"); 
%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Bienvenue, </span>Mr Admin </h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
                <form style="margin-left: 400px;"  action="" method="POST">                    
                <h5 class="card-header">Inserer Employer</h5>
                    <div class="row">
                        <div class="col-md-6">
                          <div class="card mb-4">
                            <h5 class="card-header"></h5>
                            <div class="card-body">
                              <div>
                                <label for="defaultFormControlInput" class="form-label">Nom</label>
                                <input
                                  type="text"
                                  class="form-control"
                                  name="nom"
                                  placeholder="John Doe"
                                  aria-describedby="defaultFormControlHelp"
                                />
                              </div>
                                <br>
                              <div>
                                <label for="defaultFormControlInput" class="form-label">Prenom</label>
                                <input
                                  type="text"
                                  class="form-control"
                                  name="prenom"
                                  placeholder="John Doe"
                                  aria-describedby="defaultFormControlHelp"
                                />
                              </div>
                                <br>
                            <small class="text-light fw-semibold">Sexe</small>
                              <div class="form-check mt-3">
                                <input
                                  name="sexe"
                                  class="form-check-input"
                                  type="radio"
                                  value="1"
                                  id="defaultRadio1"
                                />
                                <label class="form-check-label" for="defaultRadio1"> M </label>
                              </div>
                              <div class="form-check mt-3">
                                <input
                                  name="sexe"
                                  class="form-check-input"
                                  type="radio"
                                  value="2"
                                  id="defaultRadio1"
                                />
                                <label class="form-check-label" for="defaultRadio1"> F </label>
                              </div>
                            <br>
                              <div>
                                <label for="html5-date-input" class="col-form-label">Date de naissance</label>
                                <div class="col-md-10">
                                    <input class="form-control" name="date_de_naissance" type="date" value="2021-06-18" id="html5-date-input" />
                                </div>
                              </div>
                            <br>
                            <div class="mb-3">
                                <label for="exampleFormControlSelect1" class="form-label">Niveau Etude</label>
                                <select class="form-select" name="niveauetude" id="exampleFormControlSelect1" aria-label="Default select example">
                                    <option selected>Niveau etude</option>
                                    <%for(int i=0;i<liste2.size();i++){ %>
                                    <option value=<% out.println(liste2.get(i).getId()); %>><% out.println(liste2.get(i).getNom()); %></option>
                                    <% } %>
                                </select>
                            </div>
                            <div class="mb-3">
                                <div class="container" id="dropdownSelected">
                                  <span>Specialite</span>
                                </div>
                                <select name="specialite" multiple search='true'>
                                <% for(int i=0;i<liste1.size();i++){ %>
                                  <option value=<% out.println(liste1.get(i).getId()); %>><% out.println(liste1.get(i).getNom()); %></option>
                                <% } %>
                                </select>
                            </div>
                            <div class="mb-3">
                              <button class="btn btn-primary d-grid w-100" >Inscrir</button>
                            </div>                                
                          </div>
                                <%
                                    if((request.getAttribute("message"))!=null){
                                        out.println(request.getAttribute("message"));
                                    }
                                %>
                        </div>
                    </div>                    
                </div>
            </form>
        </div>
        <br>
        <br>
        <br>
<%@ include file="../footer.jsp" %>

