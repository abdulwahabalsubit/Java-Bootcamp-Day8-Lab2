void main() {
    Scanner input = new Scanner(System.in);
    ArrayList<Integer> elements = new ArrayList<Integer>();
    elements.add(8);
    elements.add(11);
    elements.add(13);
    elements.add(2);
    elements.add(6);
    elements.add(1);



    int arrLenght = elements.size();
    for (int i = 0; i < arrLenght - 1; i++) {
        for (int j = 0; j < arrLenght - i - 1; j++) {
            if (elements.get(j) > elements.get(j+1)) {
                int temp = elements.get(j);
                elements.set(j,elements.get(j+1)) ;
                elements.set(j+1,temp);
            }
        }
    }

//    for(Integer element : elements)
        System.out.println(elements);

}