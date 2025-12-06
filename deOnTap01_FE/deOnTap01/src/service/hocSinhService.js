const baseUrl = "http://localhost:8080/hoc-sinh"

export const fetchAllHocSinh = async () => {
    const response = await fetch(`${baseUrl}/display`);
    if (!response.ok) {
        throw new Error(response.status + ":" + await response.text())
    }
    return await response.json();
}

export const fetchAllTruongHoc = async () => {
    const response = await fetch(`${baseUrl}/truong-hoc`);
    if (!response.ok) {
        throw new Error(response.status + ":" + await response.text())
    }
    return await response.json();
}

export const fetchHocSinhById = async (id) => {
    const response = await fetch(`${baseUrl}/${id}`);
    if (!response.ok) {
        throw new Error(response.status + ":" + await response.text())
    }
    return await response.json();
}

export const addHocSinh = async (hocSinh) => {
    const response = await fetch(`${baseUrl}/add`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(hocSinh)
    });
    if (!response.ok) {
        throw new Error(response.status + ":" + await response.text())
    }
}

export const updateHocSinh = async (hocSinh) => {
    const response = await fetch(`${baseUrl}/update`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(hocSinh)
    });
    if (!response.ok) {
        throw new Error(response.status + ":" + await response.text())
    }
}

export const deleteHocSinh = async (id) => {
    const response = await fetch(`${baseUrl}/delete?id=${id}`, {
        method: "DELETE",
    });
    if (!response.ok) {
        throw new Error(response.status + ":" + await response.text())
    }
}