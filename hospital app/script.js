function searchDoctor() {

    let speciality = document.getElementById("problem").value;

    fetch("http://localhost:8080/doctor/speciality/" + speciality)
    .then(response => response.json())
    .then(data => {

        let output = "";

        data.forEach(doctor => {

            output += `
            <div class="card">
                <h2>👨‍⚕️ Dr. ${doctor.doctorName}</h2>

                <p><b>Age:</b> ${doctor.doctorAge}</p>

                <p><b>Speciality:</b> ${doctor.doctorSpeciality}</p>

                <p><b>Experience:</b> ${doctor.experience} Years</p>

                <p><b>Rating:</b> ⭐ ${doctor.rating}/5</p>

                <p><b>Hospital:</b> ${doctor.hospitalName}</p>

                <p><b>Location:</b> ${doctor.hospitalLocation}</p>
            </div>
            `;
        });

        document.getElementById("result").innerHTML = output;
    })
    .catch(error => {
        console.log(error);
        document.getElementById("result").innerHTML =
        "<h3>No doctors found</h3>";
    });
}