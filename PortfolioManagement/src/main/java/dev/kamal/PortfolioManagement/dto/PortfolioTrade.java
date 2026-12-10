import java.util.*;

public class PortfolioTrade {


        public PortfolioTrade{
            
            public static enum TradeType{
                BUY,
                SELL
            }

            private String symbol;
            private int quantity;
            private TradeType tradetype;
            private LocalDate purcahasedate;
        }

        public PortfolioTrade(String symbol, int quantity, LocalDate purcahasedate){
            
            this.symbol = symbol;
            this.quantity = quantity;
            this.purcahasedate = purcahasedate;
            this.tradetype = tradetype.BUY;
        }
        
        
}
