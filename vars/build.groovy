def call(String image){
   echo "In this stage we are building the code"
   sh "docker build -t ${image} ."
   echo "Building the code successful"
}
