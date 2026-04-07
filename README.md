# Ad Performance Aggregator

A Java console application that processes large CSV datasets (~1GB) containing advertising performance records to aggregate campaign data and generate top 10 campaigns by CTR and CPA.

## Features

- Aggregates advertising data by campaign_id
- Calculates total impressions, clicks, spend, conversions, CTR, and CPA
- Generates top 10 campaigns with highest CTR
- Generates top 10 campaigns with lowest CPA (excluding zero conversions)
- Handles large datasets efficiently with memory optimization
- CLI interface with configurable input/output paths

## Requirements

- Java 21
- Maven 3.x

## Dependencies

- Lombok 1.18.42 (for code generation)

## Setup Instructions

1. Clone the repository
2. Download the dataset: `ad_data.csv.zip` from the repository folder
3. Unzip to get `ad_data.csv` (~1GB)
4. Build the project:
   ```bash
   mvn clean compile
   ```

## How to Run

Run the application with CLI arguments:

```bash
java -cp target/classes org.example.Main --input path/to/ad_data.csv --output path/to/results/
```

Example:
```bash
java -cp target/classes org.example.Main --input src/main/resources/ad_data.csv --output result/
```

## Output Files

- `top10_ctr.csv`: Top 10 campaigns with highest CTR
- `top10_cpa.csv`: Top 10 campaigns with lowest CPA

Format:
```
campaign_id,total_impressions,total_clicks,total_spend,total_conversions,CTR,CPA
```

## Performance

- Processing time: ~X seconds (measured on test run)
- Peak memory usage: ~Y MB (measured on test run)

## Code Quality

- Clean, readable code with meaningful names
- Error handling for malformed CSV rows
- Memory-efficient processing using HashMap and PriorityQueue
- Excludes campaigns with zero conversions for CPA calculation

## Tests

Run tests with:
```bash
mvn test
```

Includes unit tests for data aggregation, CTR/CPA calculations, and top N selection.

## Docker (Optional)

Build and run with Docker:
```bash
docker build -t ad-aggregator .
docker run -v /path/to/data:/data ad-aggregator --input /data/ad_data.csv --output /data/results/
```

You can also rely on the default Docker arguments:
```bash
docker run -v /path/to/data:/data ad-aggregator
```

If you are running from the current project directory, a practical example is:
```bash
docker run --rm -v "$(pwd)/result:/data/results" -v "/absolute/path/to/ad_data.csv:/data/ad_data.csv" ad-aggregator
```
