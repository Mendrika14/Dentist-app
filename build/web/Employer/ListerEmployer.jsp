<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>


<%@page import="dao.Employer"%>
<%@page import="java.util.List"%>
        <%

            List<Employer> informa=(List<Employer>) request.getAttribute("employer");
        %>
                <div class="container-xxl flex-grow-1 container-p-y">
                  <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Bonjour /</span> Mr Admin</h4>
                  <!-- Basic Bootstrap Table -->
                    <div class="card">
                      <h5 class="card-header">Liste Employer</h5>
                      <div class="table-responsive text-nowrap">
                        <table class="table">
                            <tr>
                                <th>Nom</th>
                                <th>Prenom</th>
                                <th>Sexe</th>
                                <th>Date de Naissance</th>
                                <th>Niveau Etude</th>
                                <th>Specialite</th>
                            </tr>
                            <% for(int i=0;i<informa.size();i++){ 
                                String[] output=informa.get(i).getSpecialité();
                            %>
                            <tr>
                                <td><% out.println(informa.get(i).getNom()); %></td>
                                <td><% out.println(informa.get(i).getPrenom()); %></td>
                                <td><% out.println(informa.get(i).getSexe()); %></td>
                                <td><% out.println(informa.get(i).getDate_de_naissance()); %></td>
                                <td><% out.println(informa.get(i).getNiveau_etude()); %></td>
                                <td>
<%                                  for(int j=0;j<output.length;j++){
                                        if(j!=output.length-1){
                                            out.println(output[j]+",");                                         
                                        }
                                        else{
                                            out.println(output[j]);
                                        }
                                    }
%>
                                </td>
                                <td><a href=<% out.println("?id="+informa.get(i).getId()); %>>Choisir</a></td>
                                
                            </tr>
                            <% } %>
                        </table>
                        </div>
                    </div>
                </div>
                  <br>
                  <br>
            <%@include file="../footer.jsp" %>
