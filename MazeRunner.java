import java.util.Scanner;
public class MazeRunner {
    private final char [][]grid;
    private int playerPositionRow;
    private int playerPositionCol;
    private boolean isKeyObtianed;
    private int moveCount;
    MazeRunner(int row,int col){
        grid=new char[row][col];
        grid[0][0]='P';
        grid[grid.length-1][grid[0].length-1]='E';
        playerPositionRow=0;
        playerPositionCol=0;
        isKeyObtianed=false;
        moveCount=0;
    }
    public void start(){
        Scanner sc=new Scanner(System.in);
        printGrid();
        System.out.print("Enter Number of Bricks:");
        int noOfBrick=sc.nextInt();
        for(int i=0;i<noOfBrick;i++){
            System.out.print("Enter the position to Place the Brick:");
            int row=sc.nextInt();
            int col=sc.nextInt();
            while(grid[row][col]!='\0'){
                System.out.print("Invalid option.Enter the Position Of Brick Again:");
                row=sc.nextInt();
                col=sc.nextInt();
            }
            grid[row][col]='B';
        }
        printGrid();
        System.out.print("Enter Number of Walls:");
        int noOfWalles=sc.nextInt();
        for(int i=0;i<noOfWalles;i++){
            System.out.print("Enter the position to Place the Walls:");
            int row=sc.nextInt();
            int col=sc.nextInt();
            while(grid[row][col]!='\0'){
                System.out.print("Invalid option.Enter the Position Of Wall Again:");
                row=sc.nextInt();
                col=sc.nextInt();
            }
            grid[row][col]='*';
        }
        printGrid();
        System.out.print("Enter the Position Where The Villain Placed:");
        int row=sc.nextInt();
        int col=sc.nextInt();
        while(grid[row][col]!='\0'){
            System.out.print("Invalid option.Enter the Position Of Villian Again:");
            row=sc.nextInt();
            col=sc.nextInt();
        }
        grid[row][col]='V';
        System.out.print("Enter the Position Where The Key Placed:");
        row=sc.nextInt();
        col=sc.nextInt();
        while(grid[row][col]!='\0'){
            System.out.print("Invalid option.Enter the Position Of Key Again:");
            row=sc.nextInt();
            col=sc.nextInt();
        }
        grid[row][col]='K';
        printGrid();
        playGame();
    }
    private void printGrid(){
        for(char row[]:grid){
            for(char x:row){
                if(x=='\0'){
                    System.out.print('.'+" ");
                }else{
                    System.out.print(x+" ");
                }
            }
            System.out.println();
        }
    }
    private void playGame(){
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println();
            System.out.print("Enter the Movement(U-Up,D-Down,L-Left,R-Right,X-bomb):");
            char op=sc.next().toUpperCase().charAt(0);
            if(op=='U'){
                if(!move(-1,0)){
                    return;
                }
            }else if(op=='D'){
                if(!move(1,0)){
                    return;
                }
            }else if(op=='L'){
                if(!move(0,-1)){
                    return;
                }
            }else if(op=='R'){
                if(!move(0,1)){
                    return;
                }
            }else if(op=='X'){
                putBomb();
            }else{
                System.out.println("Invalid Option");
            }
            printGrid();
        }
    }
    private boolean move(int row,int col){
        row=playerPositionRow+row;
        col=playerPositionCol+col;
        if(!valid(row,col)){
            System.out.println("Invalid Movement.");
            return true;
        }
        if(isWall(row,col)){
            System.out.println("Can't Move Wall is There.");
            return true;
        }else if(isBrick(row,col)){
            System.out.println("Can't Move Brick is There.");
            return true;
        }else if(isVillian(row,col)){
            System.out.println("You Where Capture By Villian.");
            return false;
        }else if(isKey(row,col)){
            System.out.println("We Obtained Key.");
            grid[row][col]='\0';
            isKeyObtianed=true;
        }else if(isExit(row,col)){
            if(isKeyObtianed){
                System.out.println("You Where Exited.");
                return false;
            }else{
                System.out.println("You can't exit Because You not Have Key.");
                return true;
            }
        }
        grid[playerPositionRow][playerPositionCol]='\0';
        grid[row][col]='P';
        playerPositionRow=row;
        playerPositionCol=col;
        moveCount++;
        return true;
    }

    private void putBomb(){
        int drow[] = {-1,-1,-1,0,0,1,1,1};
        int dcol[] = {-1,0,1,-1,1,-1,0,1};
        for(int i=0;i<8;i++){
            int row=playerPositionRow+drow[i];
            int col=playerPositionCol+dcol[i];
            if(!valid(row,col)){
                continue;
            }
            if(grid[row][col]=='B'||grid[row][col]=='V'){
                grid[row][col]='\0';
            }
        }
        System.out.println("Bomb Explored.");
    }
    private boolean isWall(int row,int col){
        return grid[row][col]=='*';
    }
    private boolean isBrick(int row,int col){
        return grid[row][col]=='B';
    }
    private boolean isVillian(int row,int col){
        return grid[row][col]=='V';
    }
    private boolean isKey(int row,int col){
        return grid[row][col]=='K';
    }
    private boolean isExit(int row,int col){
        return grid[row][col]=='E';
    }
    private boolean valid(int row,int col){
        return row>=0&&row<grid.length&&col>=0&&col<grid[0].length;
    }
}
