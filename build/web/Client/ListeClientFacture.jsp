<%@page import="connection.Postgres"%>
<%@page import="java.sql.Connection"%>
<%@page import="dao.Client"%>
<%@ include file="../header.jsp" %>
<%@ include file="../navbar.jsp" %>


<%@page import="dao.Employer"%>
<%@page import="java.util.List"%>
<%

    List<Client> informa=(List<Client>) request.getAttribute("mat");
    Connection con=new Postgres().getCon();
%>
        <div class="container-xxl flex-grow-1 container-p-y">
          <h4 class="fw-bold py-3 mb-4"><span class="text-muted fw-light">Tables /</span> Basic Tables</h4>
          <!-- Basic Bootstrap Table -->
          
            <div class="card">
              <h5 class="card-header">Liste Client</h5>
              <div class="table-responsive text-nowrap">
                <table class="table">
                    <tr>
                        <th>Date</th>
                        <th></th>
                    </tr>
                    <% for(int i=0;i<informa.size();i++){ %>
                    <tr>
                        <td><% out.println(informa.get(i).getDate()); %></td>
                        <td><a href=<% out.println(request.getContextPath()+"/Client/PayerFacturation?date="+informa.get(i).getDate()+"&&id="+informa.get(i).getId()); %>>voir</a></td>
                    </tr>
                    <% } %>
                </table>
                </div>
            </div>
        </div>
          <br>
          <br>
    <%@include file="../footer.jsp" %>
