public class StackTugasMahasiswa5 {
    Mahasiswa5[] stack;
    int top;
    int size;

public StackTugasMahasiswa5(int size) {
    this.size = size;
    stack = new Mahasiswa5[size];
    top = -1;
}

public boolean isFull() {
    if (top == size - 1) {
        return true;
    } else {
        return false;
    }
}

public boolean isEmpty() {
    if (top == -1) {
        return true;
    } else {
        return false;
    }
}

public void push(Mahasiswa5 m) {
    if (!isFull()) {
        top++;
        stack[top] = m;
    } else {
        System.out.println("Stack sudah penuh! tidak bisa menambahkan tugas lagi.");
    }
}

public Mahasiswa5 pop() {
    if (!isEmpty()) {
        Mahasiswa5 m = stack[top];
        top--;
        return m;
    } else {
        System.out.println("Stack kosong! tidak ada tugas yang bisa diambil.");
        return null;
    }
}

public Mahasiswa5 peek() {
    if (!isEmpty()) {
        return stack[top];
    } else {
        System.out.println("Stack kosong! tidak ada tugas yang dikumpulkan.");
        return null;
    }
}

public void print() {
    for (int i = 0; i <= top; i++) {
        System.out.println(stack[i].nama + "\t" + stack[i].nim + "\t" + stack[i].kelas);
    }
    System.out.println("");
    }

public Mahasiswa5 lihatBawah() {
    if (!isEmpty()) {
        return stack[0];
    } else {
        System.out.println("Stack kosong!");
        return null;
    }
}

public int jumlahTugas() {
    return top + 1;
}

public String konversiDesimalKeBiner(int nilai) {
    StackKonversi5 stack = new StackKonversi5();
    while (nilai > 0) {
        int sisa = nilai % 2;
        stack.push(sisa);
        nilai = nilai / 2;
    }

    String biner = new String();
    while (!stack.isEmpty()) {
        biner += stack.pop();
    }
    return biner;
}
} 