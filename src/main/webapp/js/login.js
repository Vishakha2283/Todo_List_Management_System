function validateLoginForm()
{
    let email = document.getElementsByName("email")[0].value;
    let password = document.getElementsByName("password")[0].value;

    let emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;

    if(email == "")
    {
        alert("Email cannot be empty");
        return false;
    }

    if(!email.match(emailPattern))
    {
        alert("Enter valid email");
        return false;
    }

    if(password == "")
    {
        alert("Password cannot be empty");
        return false;
    }

    if(password.length < 6)
    {
        alert("Password must contain at least 6 characters");
        return false;
    }

    return true;
}