document.addEventListener('DOMContentLoaded', () => {

    const API_URL = '/api/car';
    const carsContainer = document.getElementById('cars-container');
    const addCarForm = document.getElementById('addCarForm');

    function fetchCars() {
        fetch(API_URL)
            .then(response => {
                if (!response.ok) {
                    throw new Error(`Помилка HTTP: ${response.status}`);
                }
                return response.json();
            })
            .then(cars => {
                carsContainer.innerHTML = '';
                if (cars.length === 0) {
                     carsContainer.innerHTML = '<p>Автомобілів не знайдено.</p>';
                } else {
                    cars.forEach(car => {
                        carsContainer.appendChild(createCarCard(car));
                    });
                }
            })
            .catch(error => {
                console.error('Помилка при отриманні авто:', error);
                carsContainer.innerHTML = '<p>Не вдалося завантажити дані про авто.</p>';
            });
    }

    function createCarCard(car) {
        const card = document.createElement('div');
        card.classList.add('car-card');
        card.innerHTML = `
            <h3>${car.model}</h3>
            <p><strong>ID:</strong> ${car.id}</p>
            <p><strong>Макс. швидкість:</strong> ${car.maxSpeed} км/год</p>
        `;
        return card;
    }

    addCarForm.addEventListener('submit', function(event) {
        event.preventDefault();

        const formData = new FormData(addCarForm);
        const newCar = {
            model: formData.get('model'),
            maxSpeed: parseInt(formData.get('maxSpeed'), 10)
        }
        fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(newCar),
        })
            .then(response => {
                if (response.status === 201) {
                    return response.json();
                } else {
                    throw new Error(`Помилка: ${response.status}`);
                }
            })
            .then(car => {
                alert(`Авто ${car.model} успішно додано! ID: ${car.id}`);
                addCarForm.reset();
                fetchCars();
            })
            .catch(error => {
                console.error('Помилка при додаванні авто:', error);
                alert('Помилка при додаванні авто.');
            });
    });
    fetchCars();
});