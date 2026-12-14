package mines;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class Board$MinesAdapter extends MouseAdapter {
   // $FF: synthetic field
   final Board this$0;

   Board$MinesAdapter(Board this$0) {
      this.this$0 = this$0;
   }

   public void mousePressed(MouseEvent e) {
      int x = e.getX();
      int y = e.getY();
      int cCol = x / 15;
      int cRow = y / 15;
      boolean rep = false;
      if (!Board.access$000(this.this$0)) {
         this.this$0.newGame();
         this.this$0.repaint();
      }

      if (x < Board.access$100(this.this$0) * 15 && y < Board.access$200(this.this$0) * 15) {
         if (e.getButton() == 3) {
            if (Board.access$300(this.this$0)[cRow * Board.access$100(this.this$0) + cCol] > 9) {
               rep = true;
               if (Board.access$300(this.this$0)[cRow * Board.access$100(this.this$0) + cCol] <= 19) {
                  if (Board.access$400(this.this$0) > 0) {
                     int[] var10000 = Board.access$300(this.this$0);
                     int var10001 = cRow * Board.access$100(this.this$0) + cCol;
                     var10000[var10001] += 10;
                     Board.access$410(this.this$0);
                     Board.access$500(this.this$0).setText(Integer.toString(Board.access$400(this.this$0)));
                  } else {
                     Board.access$500(this.this$0).setText("No marks left");
                  }
               } else {
                  int[] var7 = Board.access$300(this.this$0);
                  int var9 = cRow * Board.access$100(this.this$0) + cCol;
                  var7[var9] -= 10;
                  Board.access$408(this.this$0);
                  Board.access$500(this.this$0).setText(Integer.toString(Board.access$400(this.this$0)));
               }
            }
         } else {
            if (Board.access$300(this.this$0)[cRow * Board.access$100(this.this$0) + cCol] > 19) {
               return;
            }

            if (Board.access$300(this.this$0)[cRow * Board.access$100(this.this$0) + cCol] > 9 && Board.access$300(this.this$0)[cRow * Board.access$100(this.this$0) + cCol] < 29) {
               int[] var8 = Board.access$300(this.this$0);
               int var10 = cRow * Board.access$100(this.this$0) + cCol;
               var8[var10] -= 10;
               rep = true;
               if (Board.access$300(this.this$0)[cRow * Board.access$100(this.this$0) + cCol] == 9) {
                  Board.access$002(this.this$0, false);
               }

               if (Board.access$300(this.this$0)[cRow * Board.access$100(this.this$0) + cCol] == 0) {
                  this.this$0.find_empty_cells(cRow * Board.access$100(this.this$0) + cCol);
               }
            }
         }

         if (rep) {
            this.this$0.repaint();
         }
      }

   }
}
