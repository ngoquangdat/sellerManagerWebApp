async function drawChart(url, canvasId, label) {
    const res = await fetch(url);
    const data = await res.json();

    const labels = data.map(d => d[0]);
    const values = data.map(d => d[1]);

    new Chart(document.getElementById(canvasId), {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [{
                label: label,
                data: values,
                backgroundColor: 'rgba(54, 162, 235, 0.6)'
            }]
        }
    });
}

// 🔥 GỌI HÀM
drawChart('/api/reports/hourly', 'chartA', 'Orders per Hour');
drawChart('/api/reports/new-customers', 'chartB', 'New Customers');
drawChart('/api/reports/monthly', 'chartC', 'Monthly Sales');
